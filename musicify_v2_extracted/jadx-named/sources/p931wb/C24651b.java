package p931wb;

import ai.C8541r;
import bi.C10085x;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import ni.C20883a;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p035Bd.C0354c;
import p067D1.C0767v;
import p149Gj.C1711b;
import p161Hb.C1931s;
import p161Hb.C1932t;
import p195J3.C2454F;
import p326Pb.C4603e;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24651b implements InterfaceC25084d {

    /* JADX INFO: renamed from: e */
    public static final C8348c f84075e = C8349d.m10877a();

    /* JADX INFO: renamed from: f */
    public static boolean f84076f;

    /* JADX INFO: renamed from: a */
    public final String f84077a;

    /* JADX INFO: renamed from: b */
    public final byte[] f84078b;

    /* JADX INFO: renamed from: c */
    public final EnumC24655f f84079c;

    /* JADX INFO: renamed from: d */
    public final String f84080d;

    /* JADX INFO: renamed from: wb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {

        /* JADX INFO: renamed from: wb.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final /* synthetic */ class C26282a extends C19993x {

            /* JADX INFO: renamed from: a */
            public static final C26282a f84081a = new C26282a(C20883a.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1);

            @Override // kotlin.jvm.internal.C19993x, vi.InterfaceC23825n
            public final Object get(Object obj) {
                return obj.getClass();
            }
        }

        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            String str;
            C10085x c10085x = C10085x.f36819a;
            try {
                String str2 = response.getHeaders().get(AppleHeaderName.XAppleAmdAction);
                String str3 = response.getHeaders().get(AppleHeaderName.XAppleMdAction);
                String str4 = str2 == null ? str3 : str2;
                byte[] bytes = null;
                if (str2 == null || (str = response.getHeaders().get(AppleHeaderName.XAppleAmdData)) == null) {
                    str = str3 != null ? response.getHeaders().get(AppleHeaderName.XAppleMdData) : null;
                }
                if (str != null) {
                    bytes = str.getBytes(C1711b.f5563b);
                    C19981l.m26524f(bytes, "getBytes(...)");
                }
                byte[] bArrM19204a = C15329e.m19204a(bytes);
                EnumC24655f enumC24655f = (str2 == null || str2.length() <= 0) ? EnumC24655f.f84097V1 : EnumC24655f.V1_5_Allways;
                if (bArrM19204a != null && str4 != null) {
                    Objects.toString(enumC24655f);
                    return C0354c.m568l(new C24651b(str4, bArrM19204a, enumC24655f));
                }
                if (str4 == null) {
                    return c10085x;
                }
                Objects.toString(enumC24655f);
                return C0354c.m568l(new C24651b(str4, new byte[0], enumC24655f));
            } catch (Exception unused) {
                return c10085x;
            }
        }
    }

    public C24651b(String str, byte[] bArr, EnumC24655f anisetteVersion) {
        C19981l.m26525g(anisetteVersion, "anisetteVersion");
        this.f84077a = str;
        this.f84078b = bArr;
        this.f84079c = anisetteVersion;
        this.f84080d = C24651b.class.getSimpleName();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [wb.b] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [wb.b] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8, types: [wb.b] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) throws Throwable {
        C24652c c24652c;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        ?? r11;
        InterfaceC8346a interfaceC8346a2;
        ?? r12;
        ?? r13;
        if (abstractC18775c instanceof C24652c) {
            c24652c = (C24652c) abstractC18775c;
            int i10 = c24652c.f84086e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24652c.f84086e = i10 - Integer.MIN_VALUE;
            } else {
                c24652c = new C24652c(this, abstractC18775c);
            }
        } else {
            c24652c = new C24652c(this, abstractC18775c);
        }
        Object obj = c24652c.f84084c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24652c.f84086e;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    c24652c.f84082a = this;
                    interfaceC8346a = f84075e;
                    c24652c.f84083b = interfaceC8346a;
                    c24652c.f84086e = 1;
                    this = this;
                    if (interfaceC8346a.mo10873a(c24652c) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    InterfaceC8346a interfaceC8346a3 = c24652c.f84083b;
                    C24651b c24651b = c24652c.f84082a;
                    C8541r.m11034b(obj);
                    interfaceC8346a = interfaceC8346a3;
                    r10 = c24651b;
                } else if (i11 == 2) {
                    interfaceC8346a2 = c24652c.f84083b;
                    C24651b c24651b2 = c24652c.f84082a;
                    C8541r.m11034b(obj);
                    r12 = c24651b2;
                    Unit unit = Unit.f64582a;
                    r11 = r12;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8346a2 = c24652c.f84083b;
                    C24651b c24651b3 = c24652c.f84082a;
                    C8541r.m11034b(obj);
                    r11 = c24651b3;
                }
                interfaceC8346a = interfaceC8346a2;
                r13 = r11;
                interfaceC8346a.mo10874b(null);
                String str = r13.f84080d;
                return InterfaceC25084d.a.ReExecute;
                String str2 = r10.f84080d;
                String str3 = r10.f84077a;
                if (!str3.equalsIgnoreCase("SP")) {
                    if (str3.equalsIgnoreCase("SM")) {
                        c24652c.f84082a = r10;
                        c24652c.f84083b = interfaceC8346a;
                        c24652c.f84086e = 3;
                        if (r10.m30684d(c24652c) != enumC18475a) {
                            r11 = r10;
                            interfaceC8346a2 = interfaceC8346a;
                            interfaceC8346a = interfaceC8346a2;
                            r13 = r11;
                        }
                    } else {
                        if (!str3.equalsIgnoreCase("RP")) {
                            InterfaceC25084d.a aVar = InterfaceC25084d.a.Success;
                            interfaceC8346a.mo10874b(null);
                            return aVar;
                        }
                        r10.m30682b();
                        r13 = r10;
                    }
                    interfaceC8346a.mo10874b(null);
                    String str4 = r13.f84080d;
                    return InterfaceC25084d.a.ReExecute;
                }
                c24652c.f84082a = r10;
                c24652c.f84083b = interfaceC8346a;
                c24652c.f84086e = 2;
                if (r10.m30683c(c24652c) != enumC18475a) {
                    r12 = r10;
                    interfaceC8346a2 = interfaceC8346a;
                    Unit unit2 = Unit.f64582a;
                    r11 = r12;
                    interfaceC8346a = interfaceC8346a2;
                    r13 = r11;
                    interfaceC8346a.mo10874b(null);
                    String str5 = r13.f84080d;
                    return InterfaceC25084d.a.ReExecute;
                }
                return enumC18475a;
            } catch (Throwable th2) {
                th = th2;
                this = interfaceC8346a;
                this.mo10874b(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30682b() {
        try {
            EnumC24655f enumC24655f = this.f84079c;
            if (enumC24655f == EnumC24655f.V1_5_Allways || enumC24655f == EnumC24655f.V1_5_Automatic) {
                C12379a c12379a = C0767v.m1394e().m26796h().f65954c;
                ADIInterface.f44327a.getClass();
                c12379a.m16339c(ADIInterface.f44332f);
            } else if (enumC24655f == EnumC24655f.f84098V3) {
                C12379a c12379a2 = C0767v.m1394e().m26796h().f65954c;
                ADIInterface.f44327a.getClass();
                c12379a2.m16339c(ADIInterface.f44333g);
            } else {
                C0767v.m1394e().m26796h().f65954c.m16339c(C0767v.m1394e().m26791a().dsid());
            }
            Unit unit = Unit.f64582a;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8 A[Catch: Exception -> 0x002f, g -> 0x0128, all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:12:0x002a, B:34:0x00a0, B:36:0x00a8, B:40:0x00ae, B:42:0x00b1, B:43:0x00c2, B:46:0x00cb, B:48:0x00d6, B:50:0x00e0, B:51:0x00e9, B:55:0x0114, B:30:0x007b, B:59:0x0128), top: B:68:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1 A[Catch: Exception -> 0x002f, g -> 0x0128, all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:12:0x002a, B:34:0x00a0, B:36:0x00a8, B:40:0x00ae, B:42:0x00b1, B:43:0x00c2, B:46:0x00cb, B:48:0x00d6, B:50:0x00e0, B:51:0x00e9, B:55:0x0114, B:30:0x007b, B:59:0x0128), top: B:68:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[Catch: Exception -> 0x002f, g -> 0x0128, all -> 0x0136, TRY_ENTER, TryCatch #2 {all -> 0x0136, blocks: (B:12:0x002a, B:34:0x00a0, B:36:0x00a8, B:40:0x00ae, B:42:0x00b1, B:43:0x00c2, B:46:0x00cb, B:48:0x00d6, B:50:0x00e0, B:51:0x00e9, B:55:0x0114, B:30:0x007b, B:59:0x0128), top: B:68:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[Catch: Exception -> 0x002f, g -> 0x0128, all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:12:0x002a, B:34:0x00a0, B:36:0x00a8, B:40:0x00ae, B:42:0x00b1, B:43:0x00c2, B:46:0x00cb, B:48:0x00d6, B:50:0x00e0, B:51:0x00e9, B:55:0x0114, B:30:0x007b, B:59:0x0128), top: B:68:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009c -> B:34:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:66:0x0114
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m30683c(gi.AbstractC18775c r12) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p931wb.C24651b.m30683c(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m30684d(AbstractC18775c abstractC18775c) throws IOException {
        C24654e c24654e;
        long jM3864b;
        C24651b c24651b = this;
        if (abstractC18775c instanceof C24654e) {
            c24654e = (C24654e) abstractC18775c;
            int i10 = c24654e.f84096d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24654e.f84096d = i10 - Integer.MIN_VALUE;
            } else {
                c24654e = new C24654e(c24651b, abstractC18775c);
            }
        } else {
            c24654e = new C24654e(c24651b, abstractC18775c);
        }
        Object objM3222a = c24654e.f84094b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24654e.f84096d;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objM3222a);
            EnumC24655f enumC24655f = EnumC24655f.f84097V1;
            EnumC24655f enumC24655f2 = c24651b.f84079c;
            if (enumC24655f2 == enumC24655f) {
                jM3864b = C2454F.m3864b();
            } else if (enumC24655f2 == EnumC24655f.f84098V3) {
                ADIInterface.f44327a.getClass();
                jM3864b = ADIInterface.f44333g;
            } else {
                ADIInterface.f44327a.getClass();
                jM3864b = ADIInterface.f44332f;
            }
            long j10 = jM3864b;
            if (j10 == 0) {
                z10 = false;
            } else {
                BytePointer bytePointer = new BytePointer();
                IntPointer intPointer = new IntPointer(1);
                BytePointer bytePointer2 = new BytePointer();
                IntPointer intPointer2 = new IntPointer(1);
                ADIInterface.Companion companion = ADIInterface.f44327a;
                byte[] bArr = c24651b.f84078b;
                companion.ADISynchronize(j10, bArr, bArr.length, bytePointer, intPointer, bytePointer2, intPointer2);
                PrivateStoreApi.Companion companion2 = PrivateStoreApi.INSTANCE;
                byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
                byte[] bArrM6905f2 = C4603e.m6905f(bytePointer2, intPointer2.get());
                c24654e.f84093a = c24651b;
                c24654e.f84096d = 1;
                objM3222a = C1931s.m3222a(enumC24655f2, bArrM6905f, bArrM6905f2, c24654e);
                if (objM3222a == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Boolean.valueOf(z10);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c24651b = c24654e.f84093a;
        C8541r.m11034b(objM3222a);
        ((C1932t) objM3222a).getClass();
        String str = c24651b.f84080d;
        return Boolean.valueOf(z10);
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.Anisette;
    }
}
