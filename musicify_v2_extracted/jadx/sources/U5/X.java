package U5;

import J3.C1358q;
import M5.C1645e;
import M5.EnumC1641a;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f22126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f22127d;

        static {
            int[] iArr = new int[M5.C.b.values().length];
            try {
                iArr[M5.C.b.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[M5.C.b.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[M5.C.b.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[M5.C.b.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[M5.C.b.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[M5.C.b.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f22124a = iArr;
            int[] iArr2 = new int[EnumC1641a.values().length];
            try {
                iArr2[EnumC1641a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1641a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f22125b = iArr2;
            int[] iArr3 = new int[M5.s.values().length];
            try {
                iArr3[M5.s.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[M5.s.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[M5.s.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[M5.s.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[M5.s.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f22126c = iArr3;
            int[] iArr4 = new int[M5.A.values().length];
            try {
                iArr4[M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[M5.A.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f22127d = iArr4;
        }
    }

    public static final LinkedHashSet a(byte[] bytes) throws IOException {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length != 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            try {
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        int i10 = objectInputStream.readInt();
                        for (int i11 = 0; i11 < i10; i11++) {
                            Uri uri = Uri.parse(objectInputStream.readUTF());
                            boolean z10 = objectInputStream.readBoolean();
                            kotlin.jvm.internal.l.d(uri);
                            linkedHashSet.add(new C1645e.a(uri, z10));
                        }
                        Unit unit = Unit.f62964a;
                        objectInputStream.close();
                        Unit unit2 = Unit.f62964a;
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(objectInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    Bd.c.g(byteArrayInputStream, th4);
                    throw th5;
                }
            }
        }
        return linkedHashSet;
    }

    public static final byte[] b(androidx.work.impl.utils.h requestCompat) throws IOException {
        int[] iArrL0;
        int[] iArrL1;
        kotlin.jvm.internal.l.g(requestCompat, "requestCompat");
        int i10 = Build.VERSION.SDK_INT;
        NetworkRequest networkRequest = requestCompat.f34100a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                if (i10 >= 31) {
                    iArrL0 = networkRequest.getTransportTypes();
                    kotlin.jvm.internal.l.f(iArrL0, "getTransportTypes(...)");
                } else {
                    int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < 10; i11++) {
                        int i12 = iArr[i11];
                        if (networkRequest.hasTransport(i12)) {
                            arrayList.add(Integer.valueOf(i12));
                        }
                    }
                    iArrL0 = p042bi.v.L0(arrayList);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    iArrL1 = networkRequest.getCapabilities();
                    kotlin.jvm.internal.l.f(iArrL1, "getCapabilities(...)");
                } else {
                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                    ArrayList arrayList2 = new ArrayList();
                    for (int i13 = 0; i13 < 30; i13++) {
                        int i14 = iArr2[i13];
                        if (networkRequest.hasCapability(i14)) {
                            arrayList2.add(Integer.valueOf(i14));
                        }
                    }
                    iArrL1 = p042bi.v.L0(arrayList2);
                }
                objectOutputStream.writeInt(iArrL0.length);
                for (int i15 : iArrL0) {
                    objectOutputStream.writeInt(i15);
                }
                objectOutputStream.writeInt(iArrL1.length);
                for (int i16 : iArrL1) {
                    objectOutputStream.writeInt(i16);
                }
                Unit unit = Unit.f62964a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.l.f(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                Bd.c.g(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    public static final EnumC1641a c(int i10) {
        if (i10 == 0) {
            return EnumC1641a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return EnumC1641a.LINEAR;
        }
        throw new IllegalArgumentException(C1358q.d(i10, "Could not convert ", " to BackoffPolicy"));
    }

    public static final M5.s d(int i10) {
        if (i10 == 0) {
            return M5.s.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return M5.s.CONNECTED;
        }
        if (i10 == 2) {
            return M5.s.UNMETERED;
        }
        if (i10 == 3) {
            return M5.s.NOT_ROAMING;
        }
        if (i10 == 4) {
            return M5.s.METERED;
        }
        if (i10 == 5) {
            return M5.s.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException(C1358q.d(i10, "Could not convert ", " to NetworkType"));
    }

    public static final M5.A e(int i10) {
        if (i10 == 0) {
            return M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return M5.A.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException(C1358q.d(i10, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static final M5.C.b f(int i10) {
        if (i10 == 0) {
            return M5.C.b.ENQUEUED;
        }
        if (i10 == 1) {
            return M5.C.b.RUNNING;
        }
        if (i10 == 2) {
            return M5.C.b.SUCCEEDED;
        }
        if (i10 == 3) {
            return M5.C.b.FAILED;
        }
        if (i10 == 4) {
            return M5.C.b.BLOCKED;
        }
        if (i10 == 5) {
            return M5.C.b.CANCELLED;
        }
        throw new IllegalArgumentException(C1358q.d(i10, "Could not convert ", " to State"));
    }

    public static final int g(M5.s networkType) {
        kotlin.jvm.internal.l.g(networkType, "networkType");
        int i10 = a.f22126c[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (networkType == M5.s.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    public static final byte[] h(Set<C1645e.a> triggers) throws IOException {
        kotlin.jvm.internal.l.g(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (C1645e.a aVar : triggers) {
                    objectOutputStream.writeUTF(aVar.f12264a.toString());
                    objectOutputStream.writeBoolean(aVar.f12265b);
                }
                Unit unit = Unit.f62964a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.l.f(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                Bd.c.g(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    public static final int i(M5.C.b state) {
        kotlin.jvm.internal.l.g(state, "state");
        switch (a.f22124a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new p020ai.n();
        }
    }

    public static final androidx.work.impl.utils.h j(byte[] bytes) throws IOException {
        kotlin.jvm.internal.l.g(bytes, "bytes");
        if (bytes.length == 0) {
            return new androidx.work.impl.utils.h(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i10 = objectInputStream.readInt();
                int[] iArr = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr[i11] = objectInputStream.readInt();
                }
                int i12 = objectInputStream.readInt();
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = objectInputStream.readInt();
                }
                androidx.work.impl.utils.h hVarA = androidx.work.impl.utils.g.a(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return hVarA;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    Bd.c.g(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                Bd.c.g(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }
}
