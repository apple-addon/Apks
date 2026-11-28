package p688i6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p523Z5.EnumC8219f;
import p654g6.InterfaceC18676b;

/* JADX INFO: renamed from: i6.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19110o extends AbstractC19103h {

    /* JADX INFO: renamed from: a */
    public final Drawable f61225a;

    /* JADX INFO: renamed from: b */
    public final C19102g f61226b;

    /* JADX INFO: renamed from: c */
    public final EnumC8219f f61227c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18676b.a f61228d;

    /* JADX INFO: renamed from: e */
    public final String f61229e;

    /* JADX INFO: renamed from: f */
    public final boolean f61230f;

    /* JADX INFO: renamed from: g */
    public final boolean f61231g;

    public C19110o(Drawable drawable, C19102g c19102g, EnumC8219f enumC8219f, InterfaceC18676b.a aVar, String str, boolean z10, boolean z11) {
        this.f61225a = drawable;
        this.f61226b = c19102g;
        this.f61227c = enumC8219f;
        this.f61228d = aVar;
        this.f61229e = str;
        this.f61230f = z10;
        this.f61231g = z11;
    }

    @Override // p688i6.AbstractC19103h
    /* JADX INFO: renamed from: a */
    public final Drawable mo25307a() {
        return this.f61225a;
    }

    @Override // p688i6.AbstractC19103h
    /* JADX INFO: renamed from: b */
    public final C19102g mo25308b() {
        return this.f61226b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19110o)) {
            return false;
        }
        C19110o c19110o = (C19110o) obj;
        if (C19981l.m26521c(this.f61225a, c19110o.f61225a)) {
            return C19981l.m26521c(this.f61226b, c19110o.f61226b) && this.f61227c == c19110o.f61227c && C19981l.m26521c(this.f61228d, c19110o.f61228d) && C19981l.m26521c(this.f61229e, c19110o.f61229e) && this.f61230f == c19110o.f61230f && this.f61231g == c19110o.f61231g;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f61227c.hashCode() + ((this.f61226b.hashCode() + (this.f61225a.hashCode() * 31)) * 31)) * 31;
        InterfaceC18676b.a aVar = this.f61228d;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f61229e;
        return Boolean.hashCode(this.f61231g) + C1364j.m2296b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f61230f);
    }
}
