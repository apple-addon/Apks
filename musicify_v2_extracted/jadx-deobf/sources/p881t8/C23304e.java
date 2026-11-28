package p881t8;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: t8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23304e implements InterfaceC23302c {

    /* JADX INFO: renamed from: b */
    public static final a f77909b = new a();

    /* JADX INFO: renamed from: c */
    public static C23304e f77910c;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, EnumC23303d> f77911a = new HashMap<>();

    /* JADX INFO: renamed from: t8.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final synchronized C23304e m29612a() {
            C23304e c23304e;
            try {
                if (C23304e.f77910c == null) {
                    C23304e.f77910c = new C23304e();
                }
                c23304e = C23304e.f77910c;
                C19981l.m26522d(c23304e);
            } catch (Throwable th2) {
                throw th2;
            }
            return c23304e;
        }
    }

    /* JADX INFO: renamed from: t8.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77912a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.REQUEST_RECEIVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f77912a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized C23304e m29607a() {
        return f77909b.m29612a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29608b(String id2) {
        C19981l.m26525g(id2, "id");
        EnumC23303d enumC23303d = this.f77911a.get(id2);
        return enumC23303d != null && enumC23303d == EnumC23303d.IDLE;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29609c(String id2) {
        C19981l.m26525g(id2, "id");
        EnumC23303d enumC23303d = this.f77911a.get(id2);
        return enumC23303d != null && enumC23303d == EnumC23303d.COMPLETE;
    }

    /* JADX INFO: renamed from: d */
    public final void m29610d(String id2) {
        C19981l.m26525g(id2, "id");
        HashMap<String, EnumC23303d> map = this.f77911a;
        if (map.get(id2) == EnumC23303d.COMPLETE) {
            map.remove(id2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29611e() {
        HashMap<String, EnumC23303d> map = this.f77911a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, EnumC23303d> entry : map.entrySet()) {
            if (entry.getValue() == EnumC23303d.IDLE) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        map.keySet().removeAll(linkedHashMap.keySet());
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
        C19981l.m26525g(newState, "newState");
        EnumC23303d enumC23303d = EnumC23303d.SERVICE_CANCEL_ALL;
        HashMap<String, EnumC23303d> map = this.f77911a;
        if (newState != enumC23303d && newState != EnumC23303d.SERVICE_COMPLETE_ALL && newState != EnumC23303d.SERVICE_OUT_OF_STORAGE) {
            if (c23301b != null) {
                c23301b.getId();
                newState.toString();
                switch (b.f77912a[newState.ordinal()]) {
                    case 1:
                        map.remove(c23301b.getId());
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        map.put(c23301b.getId(), newState);
                        break;
                }
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, EnumC23303d> entry : map.entrySet()) {
            if (entry.getValue() == EnumC23303d.REQUEST_RECEIVED || entry.getValue() == EnumC23303d.IDLE || entry.getValue() == EnumC23303d.START) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.size();
        map.keySet().removeAll(linkedHashMap.keySet());
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
    }
}
