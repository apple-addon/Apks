package p090e0;

import J3.C1366x;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f57067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<g, Unit> f57069d;

    /* JADX WARN: Multi-variable type inference failed */
    public d(Object obj, String str, int i10, l<? super g, Unit> lVar) {
        super(obj);
        this.f57067b = str;
        this.f57068c = i10;
        this.f57069d = lVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuItem(key=");
        sb2.append(this.f57064a);
        sb2.append(", label=\"");
        sb2.append(this.f57067b);
        sb2.append("\", leadingIcon=");
        return C1366x.d(sb2, this.f57068c, ')');
    }
}
