package com.apple.android.music.p586ui.modal;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1505A;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p438V0.C7017y;
import p757m1.InterfaceC20527k;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15406X {

    /* JADX INFO: renamed from: a */
    public final Integer f52184a;

    /* JADX INFO: renamed from: b */
    public final String f52185b;

    /* JADX INFO: renamed from: c */
    public final File f52186c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4280i f52187d;

    /* JADX INFO: renamed from: e */
    public final long f52188e;

    /* JADX INFO: renamed from: f */
    public final float f52189f;

    /* JADX INFO: renamed from: g */
    public final float f52190g;

    /* JADX INFO: renamed from: h */
    public final String f52191h;

    /* JADX INFO: renamed from: i */
    public final Float f52192i;

    /* JADX INFO: renamed from: j */
    public final boolean f52193j;

    /* JADX INFO: renamed from: k */
    public final boolean f52194k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC4280i f52195l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC20527k f52196m;

    /* JADX INFO: renamed from: n */
    public final MediaEntity f52197n;

    public C15406X() {
        throw null;
    }

    public C15406X(Integer num, String str, File file, InterfaceC4280i interfaceC4280i, long j10, float f10, float f11, String str2, Float f12, boolean z10, InterfaceC4280i interfaceC4280i2, InterfaceC20527k interfaceC20527k, MediaEntity mediaEntity, int i10) {
        Integer num2 = (i10 & 1) != 0 ? null : num;
        String str3 = (i10 & 2) != 0 ? null : str;
        File file2 = (i10 & 4) != 0 ? null : file;
        int i11 = i10 & 8;
        InterfaceC4280i playButtonModifier = InterfaceC4280i.a.f14547a;
        InterfaceC4280i modifier = i11 != 0 ? playButtonModifier : interfaceC4280i;
        long j11 = (i10 & 16) != 0 ? C7017y.f23612i : j10;
        float f13 = (i10 & 32) != 0 ? 16 : f10;
        float f14 = (i10 & 64) != 0 ? 80 : f11;
        String str4 = (i10 & 128) != 0 ? null : str2;
        Float f15 = (i10 & 512) != 0 ? null : f12;
        boolean z11 = (32768 & i10) != 0 ? false : z10;
        playButtonModifier = (65536 & i10) == 0 ? interfaceC4280i2 : playButtonModifier;
        InterfaceC20527k interfaceC20527k2 = (262144 & i10) != 0 ? null : interfaceC20527k;
        MediaEntity mediaEntity2 = (i10 & 524288) == 0 ? mediaEntity : null;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(playButtonModifier, "playButtonModifier");
        this.f52184a = num2;
        this.f52185b = str3;
        this.f52186c = file2;
        this.f52187d = modifier;
        this.f52188e = j11;
        this.f52189f = f13;
        this.f52190g = f14;
        this.f52191h = str4;
        this.f52192i = f15;
        this.f52193j = true;
        this.f52194k = z11;
        this.f52195l = playButtonModifier;
        this.f52196m = interfaceC20527k2;
        this.f52197n = mediaEntity2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15406X)) {
            return false;
        }
        C15406X c15406x = (C15406X) obj;
        return C19981l.m26521c(this.f52184a, c15406x.f52184a) && C19981l.m26521c(this.f52185b, c15406x.f52185b) && C19981l.m26521c(this.f52186c, c15406x.f52186c) && C19981l.m26521c(this.f52187d, c15406x.f52187d) && C7017y.m9470c(this.f52188e, c15406x.f52188e) && C4292f.m6472e(this.f52189f, c15406x.f52189f) && C4292f.m6472e(this.f52190g, c15406x.f52190g) && C19981l.m26521c(this.f52191h, c15406x.f52191h) && C19981l.m26521c(this.f52192i, c15406x.f52192i) && this.f52193j == c15406x.f52193j && this.f52194k == c15406x.f52194k && C19981l.m26521c(this.f52195l, c15406x.f52195l) && C19981l.m26521c(this.f52196m, c15406x.f52196m) && C19981l.m26521c(this.f52197n, c15406x.f52197n);
    }

    public final int hashCode() {
        Integer num = this.f52184a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f52185b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        File file = this.f52186c;
        int iHashCode3 = (this.f52187d.hashCode() + ((iHashCode2 + (file == null ? 0 : file.hashCode())) * 31)) * 31;
        int i10 = C7017y.f23613j;
        int iM2290b = C1361g.m2290b(this.f52190g, C1361g.m2290b(this.f52189f, C1362h.m2292b(iHashCode3, 31, this.f52188e), 31), 31);
        String str2 = this.f52191h;
        int iHashCode4 = (iM2290b + (str2 == null ? 0 : str2.hashCode())) * 961;
        Float f10 = this.f52192i;
        int iHashCode5 = (this.f52195l.hashCode() + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 29791, 31, false), 961, this.f52193j), 31, this.f52194k)) * 961;
        InterfaceC20527k interfaceC20527k = this.f52196m;
        int iHashCode6 = (iHashCode5 + (interfaceC20527k == null ? 0 : interfaceC20527k.hashCode())) * 31;
        MediaEntity mediaEntity = this.f52197n;
        return iHashCode6 + (mediaEntity != null ? mediaEntity.hashCode() : 0);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f52188e);
        String strM6473g = C4292f.m6473g(this.f52189f);
        String strM6473g2 = C4292f.m6473g(this.f52190g);
        StringBuilder sb2 = new StringBuilder("ContextMenuImageState(drawableId=");
        sb2.append(this.f52184a);
        sb2.append(", imageData=");
        sb2.append(this.f52185b);
        sb2.append(", file=");
        sb2.append(this.f52186c);
        sb2.append(", modifier=");
        sb2.append(this.f52187d);
        sb2.append(", iconColor=");
        sb2.append(strM9476i);
        sb2.append(", iconSize=");
        C1505A.m2596c(sb2, strM6473g, ", imageSize=", strM6473g2, ", cropCode=");
        sb2.append(this.f52191h);
        sb2.append(", format=null, iconAspectRatio=");
        sb2.append(this.f52192i);
        sb2.append(", imageRatio=null, colorFilter=null, ignoreAspectRatio=false, ignoreBackgroundColor=");
        sb2.append(this.f52193j);
        sb2.append(", contentDescription=null, isPlayableContent=");
        sb2.append(this.f52194k);
        sb2.append(", playButtonModifier=");
        sb2.append(this.f52195l);
        sb2.append(", onStateCallback=null, contentScale=");
        sb2.append(this.f52196m);
        sb2.append(", mediaEntity=");
        sb2.append(this.f52197n);
        sb2.append(")");
        return sb2.toString();
    }
}
