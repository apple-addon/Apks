package androidx.car.app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ItemList {
    private final List<i> mItems;
    private final CarText mNoItemsMessage;
    private final r mOnItemVisibilityChangedDelegate;
    private final t mOnSelectedDelegate;
    private final int mSelectedIndex;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f29892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f29894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final r f29895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CarText f29896e;

        public a(ItemList itemList) {
            this.f29893b = itemList.getSelectedIndex();
            this.f29894c = itemList.getOnSelectedDelegate();
            this.f29895d = itemList.getOnItemVisibilityChangedDelegate();
            this.f29896e = itemList.getNoItemsMessage();
            this.f29892a = new ArrayList(itemList.getItems());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    public ItemList(a aVar) {
        this.mSelectedIndex = aVar.f29893b;
        this.mItems = Bi.e.l(aVar.f29892a);
        this.mNoItemsMessage = aVar.f29896e;
        this.mOnSelectedDelegate = aVar.f29894c;
        this.mOnItemVisibilityChangedDelegate = aVar.f29895d;
    }

    public static l getOnClickDelegate(i iVar) {
        if (iVar instanceof Row) {
            return ((Row) iVar).getOnClickDelegate();
        }
        if (iVar instanceof GridItem) {
            return ((GridItem) iVar).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(i iVar) {
        if (iVar instanceof Row) {
            return ((Row) iVar).getToggle();
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemList)) {
            return false;
        }
        ItemList itemList = (ItemList) obj;
        if (this.mSelectedIndex == itemList.mSelectedIndex && Objects.equals(this.mItems, itemList.mItems)) {
            if (Boolean.valueOf(this.mOnSelectedDelegate == null).equals(Boolean.valueOf(itemList.mOnSelectedDelegate == null))) {
                if (Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null).equals(Boolean.valueOf(itemList.mOnItemVisibilityChangedDelegate == null)) && Objects.equals(this.mNoItemsMessage, itemList.mNoItemsMessage)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<i> getItems() {
        List<i> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public r getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public t getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public a toBuilder() {
        return new a(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ items: ");
        List<i> list = this.mItems;
        sb2.append(list != null ? list.toString() : null);
        sb2.append(", selected: ");
        return G8.m.b(this.mSelectedIndex, "]", sb2);
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
