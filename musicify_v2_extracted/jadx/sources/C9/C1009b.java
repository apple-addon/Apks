package C9;

import com.apple.mediaservices.amskit.AMSException;
import fk.C4958b0;
import fk.J;
import fk.o0;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: C9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final class C1009b extends Exception {
    public static final C0020b Companion = new C0020b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1990b;

    /* JADX INFO: renamed from: C9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public /* synthetic */ class a implements fk.C<C1009b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1991a;
        private static final p088dk.e descriptor;

        static {
            a aVar = new a();
            f1991a = aVar;
            C4958b0 c4958b0 = new C4958b0("com.apple.android.music.mediaapi.utils.HttpException", aVar, 2);
            c4958b0.j(AMSException.ErrorStatusCode, false);
            c4958b0.j("errorBody", false);
            descriptor = c4958b0;
        }

        @Override // fk.C
        public final p044bk.c<?>[] childSerializers() {
            return new p044bk.c[]{J.f58272a, o0.f58340a};
        }

        @Override // p044bk.b
        public final Object deserialize(ek.c decoder) {
            kotlin.jvm.internal.l.g(decoder, "decoder");
            p088dk.e eVar = descriptor;
            ek.a aVarE = decoder.e(eVar);
            String strM = null;
            boolean z10 = true;
            int i10 = 0;
            int iC = 0;
            while (z10) {
                int iV0 = aVarE.v0(eVar);
                if (iV0 == -1) {
                    z10 = false;
                } else if (iV0 == 0) {
                    iC = aVarE.C(eVar, 0);
                    i10 |= 1;
                } else {
                    if (iV0 != 1) {
                        throw new p044bk.k(iV0);
                    }
                    strM = aVarE.M(eVar, 1);
                    i10 |= 2;
                }
            }
            aVarE.c(eVar);
            return new C1009b(i10, iC, strM);
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
            return descriptor;
        }

        @Override // p044bk.j
        public final void serialize(ek.d encoder, Object obj) {
            C1009b value = (C1009b) obj;
            kotlin.jvm.internal.l.g(encoder, "encoder");
            kotlin.jvm.internal.l.g(value, "value");
            p088dk.e eVar = descriptor;
            ek.b bVarMo562e = encoder.mo562e(eVar);
            bVarMo562e.Y(0, value.f1989a, eVar);
            bVarMo562e.w0(eVar, 1, value.f1990b);
            bVarMo562e.c(eVar);
        }
    }

    /* JADX INFO: renamed from: C9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0020b {
        public final p044bk.c<C1009b> serializer() {
            return a.f1991a;
        }
    }

    public /* synthetic */ C1009b(int i10, int i11, String str) {
        if (3 != (i10 & 3)) {
            Ji.e.h(i10, 3, a.f1991a.getDescriptor());
            throw null;
        }
        this.f1989a = i11;
        this.f1990b = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1009b(int i10, String errorBody) {
        super("HTTP Error " + i10 + ": " + errorBody);
        kotlin.jvm.internal.l.g(errorBody, "errorBody");
        this.f1989a = i10;
        this.f1990b = errorBody;
    }
}
