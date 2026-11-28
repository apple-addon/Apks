package com.apple.android.music.common.coil;

import Gj.w;
import kotlin.coroutines.Continuation;
import p178i6.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p074d6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f41379a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f41380b = 50;

    @Override // p074d6.i
    public final Object a(p074d6.k kVar, Continuation continuation) {
        p178i6.g gVar = kVar.f56659d;
        Object obj = gVar.f59591b;
        p198j6.g gVar2 = kVar.f56660e;
        p198j6.a aVar = gVar2.f60225a;
        int iCeil = aVar instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar).f60219a : -1;
        p198j6.a aVar2 = gVar2.f60226b;
        int i10 = aVar2 instanceof p198j6.a.C0719a ? ((p198j6.a.C0719a) aVar2).f60219a : -1;
        l.b bVar = gVar.f59612y.f59651a.get("coil_aspect_ratio");
        Float f10 = (Float) (bVar != null ? bVar.f59653a : null);
        l.b bVar2 = gVar.f59612y.f59651a.get("coil_file_format");
        String strA = (String) (bVar2 != null ? bVar2.f59653a : null);
        l.b bVar3 = gVar.f59612y.f59651a.get("coil_crop_code");
        String str = (String) (bVar3 != null ? bVar3.f59653a : null);
        if (iCeil <= 0 || i10 <= 0 || !(obj instanceof String)) {
            return kVar.b(gVar, (p150gi.c) continuation);
        }
        String str2 = (String) obj;
        float fFloatValue = f10 != null ? f10.floatValue() : iCeil / i10;
        int i11 = f41380b;
        if (iCeil % i11 != 0) {
            iCeil = ((int) Math.ceil(iCeil / i11)) * i11;
        }
        int i12 = (int) (iCeil / fFloatValue);
        if (strA == null) {
            strA = a.JPG.a();
        }
        String strB = w.B(w.B(w.B(w.B(str2, "{f}", strA), "{w}", String.valueOf(iCeil)), "{h}", String.valueOf(i12)), "{p3}", "");
        if (str == null) {
            str = "";
        }
        String strB2 = w.B(w.B(strB, "{c}", str), "/0x0bb", B3.b.a("/", iCeil, "x", i12, "bb"));
        i6.g.a aVarA = p178i6.g.a(gVar);
        aVarA.f59616c = strB2;
        return kVar.b(aVarA.a(), (p150gi.c) continuation);
    }
}
