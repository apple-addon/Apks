package de;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.Objects;
import ne.C20856m;

/* JADX INFO: renamed from: de.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18112P extends LruCache {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18123d f58266a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18112P(C18123d c18123d) {
        super(20);
        Objects.requireNonNull(c18123d);
        this.f58266a = c18123d;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z10, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        if (z10) {
            ArrayList arrayList = this.f58266a.f58291g;
            C20856m.m27427h(arrayList);
            arrayList.add(num);
        }
    }
}
