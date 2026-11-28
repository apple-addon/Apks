package com.apple.android.music.p586ui.modal;

import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p134G4.C1505A;
import p170I.C2084W;
import p214K1.C3083o;
import p294O0.InterfaceC4280i;
import p438V0.C7017y;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15419c0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i f52243a;

    /* JADX INFO: renamed from: b */
    public final String f52244b;

    /* JADX INFO: renamed from: c */
    public final long f52245c;

    /* JADX INFO: renamed from: d */
    public final C25665X f52246d;

    /* JADX INFO: renamed from: e */
    public final int f52247e;

    /* JADX INFO: renamed from: f */
    public final int f52248f;

    public C15419c0(InterfaceC4280i modifier, String str, long j10, C25665X c25665x, int i10, int i11) {
        modifier = (i11 & 1) != 0 ? InterfaceC4280i.a.f14547a : modifier;
        j10 = (i11 & 4) != 0 ? C7017y.f23612i : j10;
        c25665x = (i11 & 8) != 0 ? null : c25665x;
        i10 = (i11 & 32) != 0 ? Log.LOG_LEVEL_OFF : i10;
        C19981l.m26525g(modifier, "modifier");
        this.f52243a = modifier;
        this.f52244b = str;
        this.f52245c = j10;
        this.f52246d = c25665x;
        this.f52247e = i10;
        this.f52248f = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15419c0)) {
            return false;
        }
        C15419c0 c15419c0 = (C15419c0) obj;
        return C19981l.m26521c(this.f52243a, c15419c0.f52243a) && C19981l.m26521c(this.f52244b, c15419c0.f52244b) && C7017y.m9470c(this.f52245c, c15419c0.f52245c) && C19981l.m26521c(this.f52246d, c15419c0.f52246d) && this.f52247e == c15419c0.f52247e && this.f52248f == c15419c0.f52248f;
    }

    public final int hashCode() {
        int iHashCode = this.f52243a.hashCode() * 31;
        String str = this.f52244b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        int i10 = C7017y.f23613j;
        int iM2292b = C1362h.m2292b(iHashCode2, 31, this.f52245c);
        C25665X c25665x = this.f52246d;
        return Integer.hashCode(this.f52248f) + C2084W.m3470a(this.f52247e, (iM2292b + (c25665x != null ? c25665x.hashCode() : 0)) * 961, 31);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f52245c);
        String strM4899a = C3083o.m4899a(this.f52248f);
        StringBuilder sb2 = new StringBuilder("ContextMenuTextState(modifier=");
        sb2.append(this.f52243a);
        sb2.append(", text=");
        C1505A.m2596c(sb2, this.f52244b, ", color=", strM9476i, ", textStyle=");
        sb2.append(this.f52246d);
        sb2.append(", textAlign=null, maxLines=");
        sb2.append(this.f52247e);
        sb2.append(", overflow=");
        sb2.append(strM4899a);
        sb2.append(")");
        return sb2.toString();
    }
}
