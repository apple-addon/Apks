package com.apple.android.music.common.coil;

import gi.AbstractC18775c;
import kotlin.coroutines.Continuation;
import p025B3.C0230b;
import p149Gj.C1732w;
import p597d6.C18062k;
import p597d6.InterfaceC18060i;
import p688i6.C19102g;
import p688i6.C19107l;
import p708j6.AbstractC19315a;
import p708j6.C19321g;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11827e implements InterfaceC18060i {

    /* JADX INFO: renamed from: a */
    public static final C11827e f42571a = new C11827e();

    /* JADX INFO: renamed from: b */
    public static final int f42572b = 50;

    @Override // p597d6.InterfaceC18060i
    /* JADX INFO: renamed from: a */
    public final Object mo16013a(C18062k c18062k, Continuation continuation) {
        C19102g c19102g = c18062k.f58163d;
        Object obj = c19102g.f61154b;
        C19321g c19321g = c18062k.f58164e;
        AbstractC19315a abstractC19315a = c19321g.f61796a;
        int iCeil = abstractC19315a instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a).f61790a : -1;
        AbstractC19315a abstractC19315a2 = c19321g.f61797b;
        int i10 = abstractC19315a2 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a2).f61790a : -1;
        C19107l.b bVar = c19102g.f61177y.f61219a.get("coil_aspect_ratio");
        Float f10 = (Float) (bVar != null ? bVar.f61221a : null);
        C19107l.b bVar2 = c19102g.f61177y.f61219a.get("coil_file_format");
        String strM16011a = (String) (bVar2 != null ? bVar2.f61221a : null);
        C19107l.b bVar3 = c19102g.f61177y.f61219a.get("coil_crop_code");
        String str = (String) (bVar3 != null ? bVar3.f61221a : null);
        if (iCeil <= 0 || i10 <= 0 || !(obj instanceof String)) {
            return c18062k.m24070b(c19102g, (AbstractC18775c) continuation);
        }
        String str2 = (String) obj;
        float fFloatValue = f10 != null ? f10.floatValue() : iCeil / i10;
        int i11 = f42572b;
        if (iCeil % i11 != 0) {
            iCeil = ((int) Math.ceil(iCeil / i11)) * i11;
        }
        int i12 = (int) (iCeil / fFloatValue);
        if (strM16011a == null) {
            strM16011a = EnumC11823a.JPG.m16011a();
        }
        String strM2970B = C1732w.m2970B(C1732w.m2970B(C1732w.m2970B(C1732w.m2970B(str2, "{f}", strM16011a), "{w}", String.valueOf(iCeil)), "{h}", String.valueOf(i12)), "{p3}", "");
        if (str == null) {
            str = "";
        }
        String strM2970B2 = C1732w.m2970B(C1732w.m2970B(strM2970B, "{c}", str), "/0x0bb", C0230b.m479a("/", iCeil, "x", i12, "bb"));
        C19102g.a aVarM25309a = C19102g.m25309a(c19102g);
        aVarM25309a.f61181c = strM2970B2;
        return c18062k.m24070b(aVarM25309a.m25311a(), (AbstractC18775c) continuation);
    }
}
