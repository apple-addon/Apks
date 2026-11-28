package androidx.car.app.model;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p195J3.C2501h;
import p962y.C25221c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SectionedItemList {
    private final CarText mHeader;
    private final ItemList mItemList;

    private SectionedItemList(ItemList itemList, CarText carText) {
        this.mItemList = itemList;
        this.mHeader = carText;
    }

    public static SectionedItemList create(ItemList itemList, CharSequence charSequence) {
        Objects.requireNonNull(charSequence);
        CarText carTextCreate = CarText.create(charSequence);
        C25221c c25221c = C25221c.f86040b;
        c25221c.getClass();
        c25221c.m31328a(carTextCreate.getSpans());
        Iterator<List<CarText.SpanWrapper>> it = carTextCreate.getSpansForVariants().iterator();
        while (it.hasNext()) {
            c25221c.m31328a(it.next());
        }
        Objects.requireNonNull(itemList);
        return new SectionedItemList(itemList, carTextCreate);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SectionedItemList)) {
            return false;
        }
        SectionedItemList sectionedItemList = (SectionedItemList) obj;
        return Objects.equals(this.mItemList, sectionedItemList.mItemList) && Objects.equals(this.mHeader, sectionedItemList.mHeader);
    }

    public CarText getHeader() {
        CarText carText = this.mHeader;
        Objects.requireNonNull(carText);
        return carText;
    }

    public ItemList getItemList() {
        ItemList itemList = this.mItemList;
        Objects.requireNonNull(itemList);
        return itemList;
    }

    public int hashCode() {
        return Objects.hash(this.mItemList, this.mHeader);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ items: ");
        sb2.append(this.mItemList);
        sb2.append(", has header: ");
        return C2501h.m3991b(sb2, this.mHeader != null, "]");
    }

    private SectionedItemList() {
        this.mItemList = null;
        this.mHeader = null;
    }
}
