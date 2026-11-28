package p424U5;

import ai.C8537n;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import androidx.work.impl.utils.C9563g;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p195J3.C2519q;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p258M5.EnumC3640s;

/* JADX INFO: renamed from: U5.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6639X {

    /* JADX INFO: renamed from: U5.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22407a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f22408b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f22409c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f22410d;

        static {
            int[] iArr = new int[C3615C.b.values().length];
            try {
                iArr[C3615C.b.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C3615C.b.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C3615C.b.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C3615C.b.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C3615C.b.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C3615C.b.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f22407a = iArr;
            int[] iArr2 = new int[EnumC3622a.values().length];
            try {
                iArr2[EnumC3622a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC3622a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f22408b = iArr2;
            int[] iArr3 = new int[EnumC3640s.values().length];
            try {
                iArr3[EnumC3640s.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC3640s.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC3640s.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC3640s.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC3640s.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f22409c = iArr3;
            int[] iArr4 = new int[EnumC3613A.values().length];
            try {
                iArr4[EnumC3613A.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[EnumC3613A.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f22410d = iArr4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet m8996a(byte[] bytes) throws IOException {
        C19981l.m26525g(bytes, "bytes");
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
                            C19981l.m26522d(uri);
                            linkedHashSet.add(new C3626e.a(uri, z10));
                        }
                        Unit unit = Unit.f64582a;
                        objectInputStream.close();
                        Unit unit2 = Unit.f64582a;
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(objectInputStream, th2);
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
                    C0354c.m563g(byteArrayInputStream, th4);
                    throw th5;
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m8997b(C9564h requestCompat) throws IOException {
        int[] iArrM14425L0;
        int[] iArrM14425L1;
        C19981l.m26525g(requestCompat, "requestCompat");
        int i10 = Build.VERSION.SDK_INT;
        NetworkRequest networkRequest = requestCompat.f34621a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                if (i10 >= 31) {
                    iArrM14425L0 = networkRequest.getTransportTypes();
                    C19981l.m26524f(iArrM14425L0, "getTransportTypes(...)");
                } else {
                    int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < 10; i11++) {
                        int i12 = iArr[i11];
                        if (networkRequest.hasTransport(i12)) {
                            arrayList.add(Integer.valueOf(i12));
                        }
                    }
                    iArrM14425L0 = C10083v.m14425L0(arrayList);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    iArrM14425L1 = networkRequest.getCapabilities();
                    C19981l.m26524f(iArrM14425L1, "getCapabilities(...)");
                } else {
                    int[] iArr2 = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
                    ArrayList arrayList2 = new ArrayList();
                    for (int i13 = 0; i13 < 30; i13++) {
                        int i14 = iArr2[i13];
                        if (networkRequest.hasCapability(i14)) {
                            arrayList2.add(Integer.valueOf(i14));
                        }
                    }
                    iArrM14425L1 = C10083v.m14425L0(arrayList2);
                }
                objectOutputStream.writeInt(iArrM14425L0.length);
                for (int i15 : iArrM14425L0) {
                    objectOutputStream.writeInt(i15);
                }
                objectOutputStream.writeInt(iArrM14425L1.length);
                for (int i16 : iArrM14425L1) {
                    objectOutputStream.writeInt(i16);
                }
                Unit unit = Unit.f64582a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C19981l.m26524f(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C0354c.m563g(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final EnumC3622a m8998c(int i10) {
        if (i10 == 0) {
            return EnumC3622a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return EnumC3622a.LINEAR;
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Could not convert ", " to BackoffPolicy"));
    }

    /* JADX INFO: renamed from: d */
    public static final EnumC3640s m8999d(int i10) {
        if (i10 == 0) {
            return EnumC3640s.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return EnumC3640s.CONNECTED;
        }
        if (i10 == 2) {
            return EnumC3640s.UNMETERED;
        }
        if (i10 == 3) {
            return EnumC3640s.NOT_ROAMING;
        }
        if (i10 == 4) {
            return EnumC3640s.METERED;
        }
        if (i10 == 5) {
            return EnumC3640s.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Could not convert ", " to NetworkType"));
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC3613A m9000e(int i10) {
        if (i10 == 0) {
            return EnumC3613A.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return EnumC3613A.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    /* JADX INFO: renamed from: f */
    public static final C3615C.b m9001f(int i10) {
        if (i10 == 0) {
            return C3615C.b.ENQUEUED;
        }
        if (i10 == 1) {
            return C3615C.b.RUNNING;
        }
        if (i10 == 2) {
            return C3615C.b.SUCCEEDED;
        }
        if (i10 == 3) {
            return C3615C.b.FAILED;
        }
        if (i10 == 4) {
            return C3615C.b.BLOCKED;
        }
        if (i10 == 5) {
            return C3615C.b.CANCELLED;
        }
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Could not convert ", " to State"));
    }

    /* JADX INFO: renamed from: g */
    public static final int m9002g(EnumC3640s networkType) {
        C19981l.m26525g(networkType, "networkType");
        int i10 = a.f22409c[networkType.ordinal()];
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
        if (networkType == EnumC3640s.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
    }

    /* JADX INFO: renamed from: h */
    public static final byte[] m9003h(Set<C3626e.a> triggers) throws IOException {
        C19981l.m26525g(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                for (C3626e.a aVar : triggers) {
                    objectOutputStream.writeUTF(aVar.f12416a.toString());
                    objectOutputStream.writeBoolean(aVar.f12417b);
                }
                Unit unit = Unit.f64582a;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C19981l.m26524f(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(objectOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C0354c.m563g(byteArrayOutputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final int m9004i(C3615C.b state) {
        C19981l.m26525g(state, "state");
        switch (a.f22407a[state.ordinal()]) {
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
                throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final C9564h m9005j(byte[] bytes) throws IOException {
        C19981l.m26525g(bytes, "bytes");
        if (bytes.length == 0) {
            return new C9564h(null);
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
                C9564h c9564hM13953a = C9563g.m13953a(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return c9564hM13953a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0354c.m563g(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C0354c.m563g(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }
}
