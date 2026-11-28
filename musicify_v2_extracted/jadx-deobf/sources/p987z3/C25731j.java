package p987z3;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SharedMemory;
import java.util.Arrays;
import p047C3.C0519d0;
import p047C3.C0550x;
import p371Re.C5173M;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: z3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25731j {

    /* JADX INFO: renamed from: e */
    public static final String f88682e;

    /* JADX INFO: renamed from: f */
    public static final String f88683f;

    /* JADX INFO: renamed from: g */
    public static final String f88684g;

    /* JADX INFO: renamed from: a */
    public final byte[] f88685a;

    /* JADX INFO: renamed from: b */
    public final a f88686b = new a();

    /* JADX INFO: renamed from: c */
    public b f88687c;

    /* JADX INFO: renamed from: d */
    public c f88688d;

    /* JADX INFO: renamed from: z3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Binder {
        public a() {
        }
    }

    /* JADX INFO: renamed from: z3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final SharedMemory f88690a;

        public b(SharedMemory sharedMemory) {
            this.f88690a = sharedMemory;
        }
    }

    /* JADX INFO: renamed from: z3.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final int f88691b = C25732k.f88693a;

        /* JADX INFO: renamed from: a */
        public final BinderC25730i f88692a;

        public c(byte[] bArr) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            int length = bArr.length;
            int i10 = f88691b;
            int iM993g = C0519d0.m993g(length, i10);
            for (int i11 = 0; i11 < iM993g; i11++) {
                Bundle bundle = new Bundle();
                int i12 = i11 * i10;
                bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i12, Math.min(i12 + i10, bArr.length)));
                aVar.m9111c(bundle);
            }
            this.f88692a = new BinderC25730i(aVar.m9128g());
        }

        /* JADX INFO: renamed from: a */
        public static byte[] m32137a(Bundle bundle) {
            IBinder binder = bundle.getBinder(C25731j.f88684g);
            if (binder == null) {
                return null;
            }
            try {
                AbstractC6765E<Bundle> abstractC6765EM32136a = BinderC25730i.m32136a(binder);
                if (abstractC6765EM32136a.isEmpty()) {
                    return C0519d0.f1718f;
                }
                byte[] byteArray = ((Bundle) C5173M.m7511d(abstractC6765EM32136a)).getByteArray("bytes");
                if (byteArray == null) {
                    return null;
                }
                int size = abstractC6765EM32136a.size() - 1;
                int i10 = f88691b;
                int i11 = size * i10;
                byte[] bArr = new byte[byteArray.length + i11];
                System.arraycopy(byteArray, 0, bArr, i11, byteArray.length);
                for (int i12 = 0; i12 < size; i12++) {
                    byte[] byteArray2 = abstractC6765EM32136a.get(i12).getByteArray("bytes");
                    if (byteArray2 == null || byteArray2.length != i10) {
                        return null;
                    }
                    System.arraycopy(byteArray2, 0, bArr, i12 * i10, i10);
                }
                return bArr;
            } catch (RuntimeException e10) {
                C0550x.m1063h("Failed to read byte array from bundle list retriever", e10);
                return null;
            }
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f88682e = Integer.toString(0, 36);
        f88683f = Integer.toString(1, 36);
        f88684g = Integer.toString(2, 36);
    }

    public C25731j(byte[] bArr) {
        this.f88685a = bArr;
    }
}
