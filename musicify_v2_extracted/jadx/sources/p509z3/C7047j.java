package p509z3;

import C3.C1005x;
import C3.d0;
import Re.M;
import Uf.E;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import java.util.Arrays;

/* JADX INFO: renamed from: z3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7047j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f86753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f86754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f86755g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f86756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f86757b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f86758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f86759d;

    /* JADX INFO: renamed from: z3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Binder {
        public a() {
        }
    }

    /* JADX INFO: renamed from: z3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SharedMemory f86761a;

        public b(SharedMemory sharedMemory) {
            this.f86761a = sharedMemory;
        }
    }

    /* JADX INFO: renamed from: z3.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f86762b = C7048k.f86764a;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BinderC7046i f86763a;

        public c(byte[] bArr) {
            E.b bVar = E.f22670b;
            E.a aVar = new E.a();
            int length = bArr.length;
            int i10 = f86762b;
            int iG = d0.g(length, i10);
            for (int i11 = 0; i11 < iG; i11++) {
                Bundle bundle = new Bundle();
                int i12 = i11 * i10;
                bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i12, Math.min(i12 + i10, bArr.length)));
                aVar.c(bundle);
            }
            this.f86763a = new BinderC7046i(aVar.g());
        }

        public static byte[] a(Bundle bundle) {
            IBinder binder = bundle.getBinder(C7047j.f86755g);
            if (binder == null) {
                return null;
            }
            try {
                E<Bundle> eA = BinderC7046i.a(binder);
                if (eA.isEmpty()) {
                    return d0.f1725f;
                }
                byte[] byteArray = ((Bundle) M.d(eA)).getByteArray("bytes");
                if (byteArray == null) {
                    return null;
                }
                int size = eA.size() - 1;
                int i10 = f86762b;
                int i11 = size * i10;
                byte[] bArr = new byte[byteArray.length + i11];
                System.arraycopy(byteArray, 0, bArr, i11, byteArray.length);
                for (int i12 = 0; i12 < size; i12++) {
                    byte[] byteArray2 = eA.get(i12).getByteArray("bytes");
                    if (byteArray2 == null || byteArray2.length != i10) {
                        return null;
                    }
                    System.arraycopy(byteArray2, 0, bArr, i12 * i10, i10);
                }
                return bArr;
            } catch (RuntimeException e10) {
                C1005x.h("Failed to read byte array from bundle list retriever", e10);
                return null;
            }
        }
    }

    static {
        int i10 = d0.f1720a;
        f86753e = Integer.toString(0, 36);
        f86754f = Integer.toString(1, 36);
        f86755g = Integer.toString(2, 36);
    }

    public C7047j(byte[] bArr) {
        this.f86756a = bArr;
    }
}
