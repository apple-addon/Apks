package p912v7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p134G4.C1505A;
import p195J3.C2448C;
import p294O0.C4276e;
import p295O1.C4292f;
import p377S.C5584e;
import p985z1.C25665X;

/* JADX INFO: renamed from: v7.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23681F {

    /* JADX INFO: renamed from: a */
    public final EnumC23682G f79191a;

    /* JADX INFO: renamed from: b */
    public final C25665X f79192b;

    /* JADX INFO: renamed from: c */
    public final C4276e.a f79193c;

    /* JADX INFO: renamed from: d */
    public final C5584e.e f79194d;

    /* JADX INFO: renamed from: e */
    public final float f79195e;

    /* JADX INFO: renamed from: f */
    public final float f79196f;

    /* JADX INFO: renamed from: g */
    public final float f79197g;

    /* JADX INFO: renamed from: h */
    public final C23683H f79198h;

    /* JADX INFO: renamed from: i */
    public final C23685J f79199i;

    /* JADX INFO: renamed from: j */
    public final C23684I f79200j;

    /* JADX INFO: renamed from: k */
    public final C23704s f79201k;

    /* JADX INFO: renamed from: l */
    public final C23705t f79202l;

    /* JADX INFO: renamed from: m */
    public final C23706u f79203m;

    public C23681F(EnumC23682G mode, C25665X c25665x, C4276e.a aVar, C5584e.e horizontalArrangement, float f10, float f11, float f12, C23683H c23683h, C23685J c23685j, C23684I c23684i, C23704s c23704s, C23705t c23705t, C23706u c23706u) {
        C19981l.m26525g(mode, "mode");
        C19981l.m26525g(horizontalArrangement, "horizontalArrangement");
        this.f79191a = mode;
        this.f79192b = c25665x;
        this.f79193c = aVar;
        this.f79194d = horizontalArrangement;
        this.f79195e = f10;
        this.f79196f = f11;
        this.f79197g = f12;
        this.f79198h = c23683h;
        this.f79199i = c23685j;
        this.f79200j = c23684i;
        this.f79201k = c23704s;
        this.f79202l = c23705t;
        this.f79203m = c23706u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23681F)) {
            return false;
        }
        C23681F c23681f = (C23681F) obj;
        return this.f79191a == c23681f.f79191a && this.f79192b.equals(c23681f.f79192b) && this.f79193c.equals(c23681f.f79193c) && C19981l.m26521c(this.f79194d, c23681f.f79194d) && C4292f.m6472e(this.f79195e, c23681f.f79195e) && C4292f.m6472e(this.f79196f, c23681f.f79196f) && C4292f.m6472e(this.f79197g, c23681f.f79197g) && this.f79198h.equals(c23681f.f79198h) && this.f79199i.equals(c23681f.f79199i) && this.f79200j.equals(c23681f.f79200j) && this.f79201k.equals(c23681f.f79201k) && this.f79202l.equals(c23681f.f79202l) && this.f79203m.equals(c23681f.f79203m);
    }

    public final int hashCode() {
        return this.f79203m.hashCode() + ((this.f79202l.hashCode() + ((this.f79201k.hashCode() + ((this.f79200j.hashCode() + ((this.f79199i.hashCode() + ((this.f79198h.hashCode() + C1361g.m2290b(this.f79197g, C1361g.m2290b(this.f79196f, C1361g.m2290b(this.f79195e, (this.f79194d.hashCode() + C1361g.m2290b(this.f79193c.f14539a, C2448C.m3854c(this.f79191a.hashCode() * 31, 31, this.f79192b), 31)) * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f79195e);
        String strM6473g2 = C4292f.m6473g(this.f79196f);
        String strM6473g3 = C4292f.m6473g(this.f79197g);
        StringBuilder sb2 = new StringBuilder("CollectionHeaderLayoutConfig(mode=");
        sb2.append(this.f79191a);
        sb2.append(", captionStyle=");
        sb2.append(this.f79192b);
        sb2.append(", horizontalAlignment=");
        sb2.append(this.f79193c);
        sb2.append(", horizontalArrangement=");
        sb2.append(this.f79194d);
        sb2.append(", edgePadding=");
        sb2.append(strM6473g);
        sb2.append(", bottomPadding=");
        C1505A.m2596c(sb2, strM6473g2, ", metadataHeight=", strM6473g3, ", spacing=");
        sb2.append(this.f79198h);
        sb2.append(", title=");
        sb2.append(this.f79199i);
        sb2.append(", subtitle=");
        sb2.append(this.f79200j);
        sb2.append(", artwork=");
        sb2.append(this.f79201k);
        sb2.append(", buttons=");
        sb2.append(this.f79202l);
        sb2.append(", divider=");
        sb2.append(this.f79203m);
        sb2.append(")");
        return sb2.toString();
    }
}
