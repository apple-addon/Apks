package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ListTemplate implements A {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f29897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ItemList f29898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f29899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CarText f29900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Action f29901e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ActionStrip f29902f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList f29903g;

        public a(ListTemplate listTemplate) {
            this.f29897a = listTemplate.isLoading();
            this.f29901e = listTemplate.getHeaderAction();
            this.f29900d = listTemplate.getTitle();
            this.f29898b = listTemplate.getSingleList();
            this.f29899c = new ArrayList(listTemplate.getSectionedLists());
            this.f29902f = listTemplate.getActionStrip();
            this.f29903g = new ArrayList(listTemplate.getActions());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29904a;
    }

    public ListTemplate(a aVar) {
        this.mIsLoading = aVar.f29897a;
        this.mTitle = aVar.f29900d;
        this.mHeaderAction = aVar.f29901e;
        this.mSingleList = aVar.f29898b;
        this.mSectionedLists = Bi.e.l(aVar.f29899c);
        this.mActionStrip = aVar.f29902f;
        this.mActions = Bi.e.l(aVar.f29903g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        b bVar = new b();
        bVar.f29904a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), bVar), sectionedItemList.getHeader().toCharSequence()));
            if (bVar.f29904a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, b bVar) {
        ItemList.a aVar = new ItemList.a(itemList);
        ArrayList<i> arrayList = aVar.f29892a;
        arrayList.clear();
        for (i iVar : itemList.getItems()) {
            if (!(iVar instanceof ConversationItem)) {
                if (bVar.f29904a < 1) {
                    break;
                }
                Objects.requireNonNull(iVar);
                arrayList.add(iVar);
                bVar.f29904a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) iVar;
                if (bVar.f29904a < 2) {
                    break;
                }
                ConversationItem.b bVar2 = new ConversationItem.b(conversationItem);
                int i10 = bVar.f29904a - 1;
                bVar.f29904a = i10;
                int iMin = Math.min(i10, 10);
                int size = conversationItem.getMessages().size();
                int iMin2 = Math.min(size, iMin);
                bVar2.f29886f = conversationItem.getMessages().subList(size - iMin2, size);
                arrayList.add(new ConversationItem(bVar2));
                bVar.f29904a -= iMin2;
            }
        }
        if (aVar.f29894c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                throw new IllegalStateException("A selectable list cannot be empty");
            }
            int i11 = aVar.f29893b;
            if (i11 >= size2) {
                throw new IllegalStateException(B3.b.a("The selected item index (", i11, ") is larger than the size of the list (", size2, ")"));
            }
            for (i iVar2 : arrayList) {
                if (ItemList.getOnClickDelegate(iVar2) != null) {
                    throw new IllegalStateException("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                }
                if (ItemList.getToggle(iVar2) != null) {
                    throw new IllegalStateException("Items that belong to selectable lists can't have a toggle");
                }
            }
        }
        return new ItemList(aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListTemplate)) {
            return false;
        }
        ListTemplate listTemplate = (ListTemplate) obj;
        return this.mIsLoading == listTemplate.mIsLoading && Objects.equals(this.mTitle, listTemplate.mTitle) && Objects.equals(this.mHeaderAction, listTemplate.mHeaderAction) && Objects.equals(this.mSingleList, listTemplate.mSingleList) && Objects.equals(this.mSectionedLists, listTemplate.mSectionedLists) && Objects.equals(this.mActionStrip, listTemplate.mActionStrip) && Objects.equals(this.mActions, listTemplate.mActions);
    }

    public ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public List<SectionedItemList> getSectionedLists() {
        List<SectionedItemList> list = this.mSectionedLists;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public ItemList getSingleList() {
        return this.mSingleList;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mIsLoading), this.mTitle, this.mHeaderAction, this.mSingleList, this.mSectionedLists, this.mActionStrip);
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public a toBuilder() {
        return new a(this);
    }

    public String toString() {
        return "ListTemplate";
    }

    private ListTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mHeaderAction = null;
        this.mSingleList = null;
        List list = Collections.EMPTY_LIST;
        this.mSectionedLists = list;
        this.mActionStrip = null;
        this.mActions = list;
    }
}
