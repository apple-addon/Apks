package com.apple.android.music.ui.modal;

import V0.C2558y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.File;
import p252m1.InterfaceC5453k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f50809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f50811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0.i f50812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f50813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f50814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f50815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f50817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f50818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f50819k;
    public final O0.i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InterfaceC5453k f50820m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MediaEntity f50821n;

    public X() {
        throw null;
    }

    public X(Integer num, String str, File file, O0.i iVar, long j10, float f10, float f11, String str2, Float f12, boolean z10, O0.i iVar2, InterfaceC5453k interfaceC5453k, MediaEntity mediaEntity, int i10) {
        Integer num2 = (i10 & 1) != 0 ? null : num;
        String str3 = (i10 & 2) != 0 ? null : str;
        File file2 = (i10 & 4) != 0 ? null : file;
        int i11 = i10 & 8;
        O0.i playButtonModifier = O0.i.a.f14365a;
        O0.i modifier = i11 != 0 ? playButtonModifier : iVar;
        long j11 = (i10 & 16) != 0 ? C2558y.f23311i : j10;
        float f13 = (i10 & 32) != 0 ? 16 : f10;
        float f14 = (i10 & 64) != 0 ? 80 : f11;
        String str4 = (i10 & 128) != 0 ? null : str2;
        Float f15 = (i10 & 512) != 0 ? null : f12;
        boolean z11 = (32768 & i10) != 0 ? false : z10;
        playButtonModifier = (65536 & i10) == 0 ? iVar2 : playButtonModifier;
        InterfaceC5453k interfaceC5453k2 = (262144 & i10) != 0 ? null : interfaceC5453k;
        MediaEntity mediaEntity2 = (i10 & 524288) == 0 ? mediaEntity : null;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(playButtonModifier, "playButtonModifier");
        this.f50809a = num2;
        this.f50810b = str3;
        this.f50811c = file2;
        this.f50812d = modifier;
        this.f50813e = j11;
        this.f50814f = f13;
        this.f50815g = f14;
        this.f50816h = str4;
        this.f50817i = f15;
        this.f50818j = true;
        this.f50819k = z11;
        this.l = playButtonModifier;
        this.f50820m = interfaceC5453k2;
        this.f50821n = mediaEntity2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return kotlin.jvm.internal.l.c(this.f50809a, x10.f50809a) && kotlin.jvm.internal.l.c(this.f50810b, x10.f50810b) && kotlin.jvm.internal.l.c(this.f50811c, x10.f50811c) && kotlin.jvm.internal.l.c(this.f50812d, x10.f50812d) && C2558y.c(this.f50813e, x10.f50813e) && O1.f.e(this.f50814f, x10.f50814f) && O1.f.e(this.f50815g, x10.f50815g) && kotlin.jvm.internal.l.c(this.f50816h, x10.f50816h) && kotlin.jvm.internal.l.c(this.f50817i, x10.f50817i) && this.f50818j == x10.f50818j && this.f50819k == x10.f50819k && kotlin.jvm.internal.l.c(this.l, x10.l) && kotlin.jvm.internal.l.c(this.f50820m, x10.f50820m) && kotlin.jvm.internal.l.c(this.f50821n, x10.f50821n);
    }

    public final int hashCode() {
        Integer num = this.f50809a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f50810b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        File file = this.f50811c;
        int iHashCode3 = (this.f50812d.hashCode() + ((iHashCode2 + (file == null ? 0 : file.hashCode())) * 31)) * 31;
        int i10 = C2558y.f23312j;
        int iB = F9.g.b(this.f50815g, F9.g.b(this.f50814f, F9.h.b(iHashCode3, 31, this.f50813e), 31), 31);
        String str2 = this.f50816h;
        int iHashCode4 = (iB + (str2 == null ? 0 : str2.hashCode())) * 961;
        Float f10 = this.f50817i;
        int iHashCode5 = (this.l.hashCode() + F9.j.b(F9.j.b(F9.j.b((iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 29791, 31, false), 961, this.f50818j), 31, this.f50819k)) * 961;
        InterfaceC5453k interfaceC5453k = this.f50820m;
        int iHashCode6 = (iHashCode5 + (interfaceC5453k == null ? 0 : interfaceC5453k.hashCode())) * 31;
        MediaEntity mediaEntity = this.f50821n;
        return iHashCode6 + (mediaEntity != null ? mediaEntity.hashCode() : 0);
    }

    public final String toString() {
        String strI = C2558y.i(this.f50813e);
        String strG = O1.f.g(this.f50814f);
        String strG2 = O1.f.g(this.f50815g);
        StringBuilder sb2 = new StringBuilder("ContextMenuImageState(drawableId=");
        sb2.append(this.f50809a);
        sb2.append(", imageData=");
        sb2.append(this.f50810b);
        sb2.append(", file=");
        sb2.append(this.f50811c);
        sb2.append(", modifier=");
        sb2.append(this.f50812d);
        sb2.append(", iconColor=");
        sb2.append(strI);
        sb2.append(", iconSize=");
        G4.A.c(sb2, strG, ", imageSize=", strG2, ", cropCode=");
        sb2.append(this.f50816h);
        sb2.append(", format=null, iconAspectRatio=");
        sb2.append(this.f50817i);
        sb2.append(", imageRatio=null, colorFilter=null, ignoreAspectRatio=false, ignoreBackgroundColor=");
        sb2.append(this.f50818j);
        sb2.append(", contentDescription=null, isPlayableContent=");
        sb2.append(this.f50819k);
        sb2.append(", playButtonModifier=");
        sb2.append(this.l);
        sb2.append(", onStateCallback=null, contentScale=");
        sb2.append(this.f50820m);
        sb2.append(", mediaEntity=");
        sb2.append(this.f50821n);
        sb2.append(")");
        return sb2.toString();
    }
}
