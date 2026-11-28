package androidx.car.app.model;

import androidx.car.app.messaging.model.ConversationItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p025B3.C0230b;
import p040Bi.C0414e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ListTemplate implements InterfaceC8710A {
    static final int MAX_ALLOWED_ITEMS = 100;
    static final int MAX_MESSAGES_PER_CONVERSATION = 10;
    private final ActionStrip mActionStrip;
    private final List<Action> mActions;
    private final Action mHeaderAction;
    private final boolean mIsLoading;
    private final List<SectionedItemList> mSectionedLists;
    private final ItemList mSingleList;
    private final CarText mTitle;

    /* JADX INFO: renamed from: androidx.car.app.model.ListTemplate$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8723a {

        /* JADX INFO: renamed from: a */
        public final boolean f30334a;

        /* JADX INFO: renamed from: b */
        public final ItemList f30335b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f30336c;

        /* JADX INFO: renamed from: d */
        public final CarText f30337d;

        /* JADX INFO: renamed from: e */
        public final Action f30338e;

        /* JADX INFO: renamed from: f */
        public final ActionStrip f30339f;

        /* JADX INFO: renamed from: g */
        public final ArrayList f30340g;

        public C8723a(ListTemplate listTemplate) {
            this.f30334a = listTemplate.isLoading();
            this.f30338e = listTemplate.getHeaderAction();
            this.f30337d = listTemplate.getTitle();
            this.f30335b = listTemplate.getSingleList();
            this.f30336c = new ArrayList(listTemplate.getSectionedLists());
            this.f30339f = listTemplate.getActionStrip();
            this.f30340g = new ArrayList(listTemplate.getActions());
        }
    }

    /* JADX INFO: renamed from: androidx.car.app.model.ListTemplate$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8724b {

        /* JADX INFO: renamed from: a */
        public int f30341a;
    }

    public ListTemplate(C8723a c8723a) {
        this.mIsLoading = c8723a.f30334a;
        this.mTitle = c8723a.f30337d;
        this.mHeaderAction = c8723a.f30338e;
        this.mSingleList = c8723a.f30335b;
        this.mSectionedLists = C0414e.m743l(c8723a.f30336c);
        this.mActionStrip = c8723a.f30339f;
        this.mActions = C0414e.m743l(c8723a.f30340g);
    }

    public static List<SectionedItemList> getTruncatedCopy(List<SectionedItemList> list) {
        C8724b c8724b = new C8724b();
        c8724b.f30341a = 100;
        ArrayList arrayList = new ArrayList();
        for (SectionedItemList sectionedItemList : list) {
            arrayList.add(SectionedItemList.create(truncate(sectionedItemList.getItemList(), c8724b), sectionedItemList.getHeader().toCharSequence()));
            if (c8724b.f30341a <= 0) {
                break;
            }
        }
        return arrayList;
    }

    public static ItemList truncate(ItemList itemList, C8724b c8724b) {
        ItemList.C8720a c8720a = new ItemList.C8720a(itemList);
        ArrayList<InterfaceC8750i> arrayList = c8720a.f30329a;
        arrayList.clear();
        for (InterfaceC8750i interfaceC8750i : itemList.getItems()) {
            if (!(interfaceC8750i instanceof ConversationItem)) {
                if (c8724b.f30341a < 1) {
                    break;
                }
                Objects.requireNonNull(interfaceC8750i);
                arrayList.add(interfaceC8750i);
                c8724b.f30341a--;
            } else {
                ConversationItem conversationItem = (ConversationItem) interfaceC8750i;
                if (c8724b.f30341a < 2) {
                    break;
                }
                ConversationItem.C8705b c8705b = new ConversationItem.C8705b(conversationItem);
                int i10 = c8724b.f30341a - 1;
                c8724b.f30341a = i10;
                int iMin = Math.min(i10, 10);
                int size = conversationItem.getMessages().size();
                int iMin2 = Math.min(size, iMin);
                c8705b.f30323f = conversationItem.getMessages().subList(size - iMin2, size);
                arrayList.add(new ConversationItem(c8705b));
                c8724b.f30341a -= iMin2;
            }
        }
        if (c8720a.f30331c != null) {
            int size2 = arrayList.size();
            if (size2 == 0) {
                throw new IllegalStateException("A selectable list cannot be empty");
            }
            int i11 = c8720a.f30330b;
            if (i11 >= size2) {
                throw new IllegalStateException(C0230b.m479a("The selected item index (", i11, ") is larger than the size of the list (", size2, ")"));
            }
            for (InterfaceC8750i interfaceC8750i2 : arrayList) {
                if (ItemList.getOnClickDelegate(interfaceC8750i2) != null) {
                    throw new IllegalStateException("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                }
                if (ItemList.getToggle(interfaceC8750i2) != null) {
                    throw new IllegalStateException("Items that belong to selectable lists can't have a toggle");
                }
            }
        }
        return new ItemList(c8720a);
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

    public C8723a toBuilder() {
        return new C8723a(this);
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
