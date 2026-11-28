package p984z0;

import kotlin.jvm.internal.C19981l;
import p903uj.AbstractC23577g;

/* JADX INFO: renamed from: z0.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25570b1 extends AbstractC23577g {

    /* JADX INFO: renamed from: a */
    public final AbstractC23577g f87911a;

    /* JADX INFO: renamed from: b */
    public final int f87912b;

    public C25570b1(AbstractC23577g abstractC23577g, int i10) {
        this.f87911a = abstractC23577g;
        this.f87912b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25570b1)) {
            return false;
        }
        C25570b1 c25570b1 = (C25570b1) obj;
        return C19981l.m26521c(c25570b1.f87911a, this.f87911a) && c25570b1.f87912b == this.f87912b;
    }

    public final int hashCode() {
        return this.f87911a.hashCode() + (this.f87912b * 31);
    }
}
