package com.apple.android.music.storeapi.model.responses.social;

import com.apple.android.music.storeapi.model.content.ContentItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/social/ProductContainer;", "", "results", "", "", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "<init>", "(Ljava/util/Map;)V", "getResults", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ProductContainer {
    private final Map<String, ContentItem> results;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductContainer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductContainer copy$default(ProductContainer productContainer, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = productContainer.results;
        }
        return productContainer.copy(map);
    }

    public final Map<String, ContentItem> component1() {
        return this.results;
    }

    public final ProductContainer copy(Map<String, ? extends ContentItem> results) {
        return new ProductContainer(results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductContainer) && C19981l.m26521c(this.results, ((ProductContainer) other).results);
    }

    public final Map<String, ContentItem> getResults() {
        return this.results;
    }

    public int hashCode() {
        Map<String, ContentItem> map = this.results;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return "ProductContainer(results=" + this.results + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductContainer(Map<String, ? extends ContentItem> map) {
        this.results = map;
    }

    public /* synthetic */ ProductContainer(Map map, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : map);
    }
}
