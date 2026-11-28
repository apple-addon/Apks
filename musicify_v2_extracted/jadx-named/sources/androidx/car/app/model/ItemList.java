package androidx.car.app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p040Bi.C0414e;
import p138G8.C1592m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ItemList {
    private final List<InterfaceC8750i> mItems;
    private final CarText mNoItemsMessage;
    private final InterfaceC8759r mOnItemVisibilityChangedDelegate;
    private final InterfaceC8764t mOnSelectedDelegate;
    private final int mSelectedIndex;

    /* JADX INFO: renamed from: androidx.car.app.model.ItemList$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8720a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f30329a;

        /* JADX INFO: renamed from: b */
        public final int f30330b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC8764t f30331c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC8759r f30332d;

        /* JADX INFO: renamed from: e */
        public final CarText f30333e;

        public C8720a(ItemList itemList) {
            this.f30330b = itemList.getSelectedIndex();
            this.f30331c = itemList.getOnSelectedDelegate();
            this.f30332d = itemList.getOnItemVisibilityChangedDelegate();
            this.f30333e = itemList.getNoItemsMessage();
            this.f30329a = new ArrayList(itemList.getItems());
        }
    }

    /* JADX INFO: renamed from: androidx.car.app.model.ItemList$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8721b {
    }

    /* JADX INFO: renamed from: androidx.car.app.model.ItemList$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8722c {
    }

    public ItemList(C8720a c8720a) {
        this.mSelectedIndex = c8720a.f30330b;
        this.mItems = C0414e.m743l(c8720a.f30329a);
        this.mNoItemsMessage = c8720a.f30333e;
        this.mOnSelectedDelegate = c8720a.f30331c;
        this.mOnItemVisibilityChangedDelegate = c8720a.f30332d;
    }

    public static InterfaceC8753l getOnClickDelegate(InterfaceC8750i interfaceC8750i) {
        if (interfaceC8750i instanceof Row) {
            return ((Row) interfaceC8750i).getOnClickDelegate();
        }
        if (interfaceC8750i instanceof GridItem) {
            return ((GridItem) interfaceC8750i).getOnClickDelegate();
        }
        return null;
    }

    public static Toggle getToggle(InterfaceC8750i interfaceC8750i) {
        if (interfaceC8750i instanceof Row) {
            return ((Row) interfaceC8750i).getToggle();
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

    public List<InterfaceC8750i> getItems() {
        List<InterfaceC8750i> list = this.mItems;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public InterfaceC8759r getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public InterfaceC8764t getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSelectedIndex), this.mItems, Boolean.valueOf(this.mOnSelectedDelegate == null), Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), this.mNoItemsMessage);
    }

    public C8720a toBuilder() {
        return new C8720a(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ items: ");
        List<InterfaceC8750i> list = this.mItems;
        sb2.append(list != null ? list.toString() : null);
        sb2.append(", selected: ");
        return C1592m.m2677b(this.mSelectedIndex, "]", sb2);
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = Collections.EMPTY_LIST;
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }
}
