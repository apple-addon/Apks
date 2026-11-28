package p377S;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: S.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/I;", "Lo1/Y;", "LS/J;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5536I extends AbstractC20986Y<C5539J> {

    /* JADX INFO: renamed from: a */
    public final EnumC5530G f18832a;

    /* JADX INFO: renamed from: b */
    public final float f18833b;

    public C5536I(EnumC5530G enumC5530G, float f10) {
        this.f18832a = enumC5530G;
        this.f18833b = f10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5539J c5539j = new C5539J();
        c5539j.f18839L = this.f18832a;
        c5539j.f18840M = this.f18833b;
        return c5539j;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5539J c5539j = (C5539J) cVar;
        c5539j.f18839L = this.f18832a;
        c5539j.f18840M = this.f18833b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5536I)) {
            return false;
        }
        C5536I c5536i = (C5536I) obj;
        return this.f18832a == c5536i.f18832a && this.f18833b == c5536i.f18833b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18833b) + (this.f18832a.hashCode() * 31);
    }
}
