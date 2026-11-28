package androidx.car.app.model;

import J3.C1340h;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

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
        p485y.c cVar = p485y.c.f84178b;
        cVar.getClass();
        cVar.a(carTextCreate.getSpans());
        Iterator<List<CarText.SpanWrapper>> it = carTextCreate.getSpansForVariants().iterator();
        while (it.hasNext()) {
            cVar.a(it.next());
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
        return C1340h.b(sb2, this.mHeader != null, "]");
    }

    private SectionedItemList() {
        this.mItemList = null;
        this.mHeader = null;
    }
}
