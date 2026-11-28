package p457wb;

import D1.v;
import Gj.C1150b;
import Hb.s;
import Hb.t;
import J3.F;
import Zj.c;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.e;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.PrivateStoreApi;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p020ai.r;
import p476xb.d;

/* JADX INFO: renamed from: wb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6709b implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f82231e = Zj.d.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f82232f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f82234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f82235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82236d;

    /* JADX INFO: renamed from: wb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {

        /* JADX INFO: renamed from: wb.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final /* synthetic */ class C0871a extends x {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0871a f82237a = new C0871a(p287ni.a.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1);

            @Override // kotlin.jvm.internal.x, p445vi.n
            public final Object get(Object obj) {
                return obj.getClass();
            }
        }

        @Override // xb.d.b
        public final List<d> a(Response response) {
            String str;
            p042bi.x xVar = p042bi.x.f36258a;
            try {
                String str2 = response.getHeaders().get(AppleHeaderName.XAppleAmdAction);
                String str3 = response.getHeaders().get(AppleHeaderName.XAppleMdAction);
                String str4 = str2 == null ? str3 : str2;
                byte[] bytes = null;
                if (str2 == null || (str = response.getHeaders().get(AppleHeaderName.XAppleAmdData)) == null) {
                    str = str3 != null ? response.getHeaders().get(AppleHeaderName.XAppleMdData) : null;
                }
                if (str != null) {
                    bytes = str.getBytes(C1150b.f5517b);
                    l.f(bytes, "getBytes(...)");
                }
                byte[] bArrA = e.a(bytes);
                f fVar = (str2 == null || str2.length() <= 0) ? f.f82253V1 : f.V1_5_Allways;
                if (bArrA != null && str4 != null) {
                    Objects.toString(fVar);
                    return Bd.c.l(new C6709b(str4, bArrA, fVar));
                }
                if (str4 == null) {
                    return xVar;
                }
                Objects.toString(fVar);
                return Bd.c.l(new C6709b(str4, new byte[0], fVar));
            } catch (Exception unused) {
                return xVar;
            }
        }
    }

    public C6709b(String str, byte[] bArr, f anisetteVersion) {
        l.g(anisetteVersion, "anisetteVersion");
        this.f82233a = str;
        this.f82234b = bArr;
        this.f82235c = anisetteVersion;
        this.f82236d = C6709b.class.getSimpleName();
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
    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) throws Throwable {
        C6710c c6710c;
        Zj.a aVar2;
        ?? r10;
        ?? r11;
        Zj.a aVar3;
        ?? r12;
        ?? r13;
        if (cVar instanceof C6710c) {
            c6710c = (C6710c) cVar;
            int i10 = c6710c.f82242e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6710c.f82242e = i10 - Integer.MIN_VALUE;
            } else {
                c6710c = new C6710c(this, cVar);
            }
        } else {
            c6710c = new C6710c(this, cVar);
        }
        Object obj = c6710c.f82240c;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c6710c.f82242e;
        try {
            try {
                if (i11 == 0) {
                    r.b(obj);
                    c6710c.f82238a = this;
                    aVar2 = f82231e;
                    c6710c.f82239b = aVar2;
                    c6710c.f82242e = 1;
                    this = this;
                    if (aVar2.a(c6710c) != aVar4) {
                    }
                    return aVar4;
                }
                if (i11 == 1) {
                    Zj.a aVar5 = c6710c.f82239b;
                    C6709b c6709b = c6710c.f82238a;
                    r.b(obj);
                    aVar2 = aVar5;
                    r10 = c6709b;
                } else if (i11 == 2) {
                    aVar3 = c6710c.f82239b;
                    C6709b c6709b2 = c6710c.f82238a;
                    r.b(obj);
                    r12 = c6709b2;
                    Unit unit = Unit.f62964a;
                    r11 = r12;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar3 = c6710c.f82239b;
                    C6709b c6709b3 = c6710c.f82238a;
                    r.b(obj);
                    r11 = c6709b3;
                }
                aVar2 = aVar3;
                r13 = r11;
                aVar2.b(null);
                String str = r13.f82236d;
                return d.a.ReExecute;
                String str2 = r10.f82236d;
                String str3 = r10.f82233a;
                if (!str3.equalsIgnoreCase("SP")) {
                    if (str3.equalsIgnoreCase("SM")) {
                        c6710c.f82238a = r10;
                        c6710c.f82239b = aVar2;
                        c6710c.f82242e = 3;
                        if (r10.d(c6710c) != aVar4) {
                            r11 = r10;
                            aVar3 = aVar2;
                            aVar2 = aVar3;
                            r13 = r11;
                        }
                    } else {
                        if (!str3.equalsIgnoreCase("RP")) {
                            d.a aVar6 = d.a.Success;
                            aVar2.b(null);
                            return aVar6;
                        }
                        r10.b();
                        r13 = r10;
                    }
                    aVar2.b(null);
                    String str4 = r13.f82236d;
                    return d.a.ReExecute;
                }
                c6710c.f82238a = r10;
                c6710c.f82239b = aVar2;
                c6710c.f82242e = 2;
                if (r10.c(c6710c) != aVar4) {
                    r12 = r10;
                    aVar3 = aVar2;
                    Unit unit2 = Unit.f62964a;
                    r11 = r12;
                    aVar2 = aVar3;
                    r13 = r11;
                    aVar2.b(null);
                    String str5 = r13.f82236d;
                    return d.a.ReExecute;
                }
                return aVar4;
            } catch (Throwable th2) {
                th = th2;
                this = aVar2;
                this.b(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b() {
        try {
            f fVar = this.f82235c;
            if (fVar == f.V1_5_Allways || fVar == f.V1_5_Automatic) {
                com.apple.android.music.foothill.impl.a aVar = v.e().h().f64312c;
                ADIInterface.f43113a.getClass();
                aVar.c(ADIInterface.f43118f);
            } else if (fVar == f.f82254V3) {
                com.apple.android.music.foothill.impl.a aVar2 = v.e().h().f64312c;
                ADIInterface.f43113a.getClass();
                aVar2.c(ADIInterface.f43119g);
            } else {
                v.e().h().f64312c.c(v.e().a().dsid());
            }
            Unit unit = Unit.f62964a;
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
    public final java.lang.Object c(p150gi.c r12) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p457wb.C6709b.c(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(p150gi.c cVar) throws IOException {
        e eVar;
        long jB;
        C6709b c6709b = this;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f82252d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f82252d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(c6709b, cVar);
            }
        } else {
            eVar = new e(c6709b, cVar);
        }
        Object objA = eVar.f82250b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f82252d;
        boolean z10 = true;
        if (i11 == 0) {
            r.b(objA);
            f fVar = f.f82253V1;
            f fVar2 = c6709b.f82235c;
            if (fVar2 == fVar) {
                jB = F.b();
            } else if (fVar2 == f.f82254V3) {
                ADIInterface.f43113a.getClass();
                jB = ADIInterface.f43119g;
            } else {
                ADIInterface.f43113a.getClass();
                jB = ADIInterface.f43118f;
            }
            long j10 = jB;
            if (j10 == 0) {
                z10 = false;
            } else {
                BytePointer bytePointer = new BytePointer();
                IntPointer intPointer = new IntPointer(1);
                BytePointer bytePointer2 = new BytePointer();
                IntPointer intPointer2 = new IntPointer(1);
                ADIInterface.Companion companion = ADIInterface.f43113a;
                byte[] bArr = c6709b.f82234b;
                companion.ADISynchronize(j10, bArr, bArr.length, bytePointer, intPointer, bytePointer2, intPointer2);
                PrivateStoreApi.Companion companion2 = PrivateStoreApi.INSTANCE;
                byte[] bArrF = Pb.e.f(bytePointer, intPointer.get());
                byte[] bArrF2 = Pb.e.f(bytePointer2, intPointer2.get());
                eVar.f82249a = c6709b;
                eVar.f82252d = 1;
                objA = s.a(fVar2, bArrF, bArrF2, eVar);
                if (objA == aVar) {
                    return aVar;
                }
            }
            return Boolean.valueOf(z10);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6709b = eVar.f82249a;
        r.b(objA);
        ((t) objA).getClass();
        String str = c6709b.f82236d;
        return Boolean.valueOf(z10);
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.Anisette;
    }
}
