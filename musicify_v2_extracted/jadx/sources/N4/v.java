package N4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends i implements ServiceConnection {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f12910Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public a f12911H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f12912L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C2.b f12913M;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ComponentName f12914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f12915k;
    public final ArrayList<b> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12917y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Messenger f12918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f12919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Messenger f12920c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12924g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12921d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12922e = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final SparseArray<m.c> f12925h = new SparseArray<>();

        /* JADX INFO: renamed from: N4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0125a implements Runnable {
            public RunnableC0125a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                v vVar = v.this;
                if (vVar.f12911H == aVar) {
                    vVar.j();
                }
            }
        }

        public a(Messenger messenger) {
            this.f12918a = messenger;
            d dVar = new d(this);
            this.f12919b = dVar;
            this.f12920c = new Messenger(dVar);
        }

        public final void a(int i10) {
            int i11 = this.f12921d;
            this.f12921d = i11 + 1;
            b(5, i11, i10, null, null);
        }

        public final boolean b(int i10, int i11, int i12, Bundle bundle, Bundle bundle2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = i11;
            messageObtain.arg2 = i12;
            messageObtain.obj = bundle;
            messageObtain.setData(bundle2);
            messageObtain.replyTo = this.f12920c;
            try {
                this.f12918a.send(messageObtain);
                return true;
            } catch (DeadObjectException | RemoteException unused) {
                return false;
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            v vVar = v.this;
            vVar.f12915k.post(new RunnableC0125a());
        }

        public final void c(int i10, int i11) {
            Bundle bundleB = F9.f.b(i11, "volume");
            int i12 = this.f12921d;
            this.f12921d = i12 + 1;
            b(7, i12, i10, null, bundleB);
        }

        public final void d(int i10, int i11) {
            Bundle bundleB = F9.f.b(i11, "volume");
            int i12 = this.f12921d;
            this.f12921d = i12 + 1;
            b(8, i12, i10, null, bundleB);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(a aVar);

        int b();

        void c();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Handler {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<a> f12928a;

        public d(a aVar) {
            this.f12928a = new WeakReference<>(aVar);
        }

        /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x0058  */
        /* JADX WARN: Code duplicated, block: B:23:0x0062  */
        /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            i.b.a aVar;
            C2.b bVar;
            i.e eVar;
            N4.a aVar2;
            a aVar3 = this.f12928a.get();
            if (aVar3 != null) {
                int i10 = message.what;
                int i11 = message.arg1;
                int i12 = message.arg2;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                SparseArray<m.c> sparseArray = aVar3.f12925h;
                v vVar = v.this;
                b bVar2 = null;
                ArrayList<b> arrayList = vVar.l;
                switch (i10) {
                    case 0:
                        if (i11 == aVar3.f12924g) {
                            aVar3.f12924g = 0;
                            if (vVar.f12911H == aVar3) {
                                vVar.k();
                            }
                        }
                        m.c cVar = sparseArray.get(i11);
                        if (cVar != null) {
                            sparseArray.remove(i11);
                            cVar.a(null);
                            return;
                        }
                        return;
                    case 1:
                        return;
                    case 2:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle = (Bundle) obj;
                            if (aVar3.f12923f == 0 && i11 == aVar3.f12924g && i12 >= 1) {
                                aVar3.f12924g = 0;
                                aVar3.f12923f = i12;
                                k kVarA = k.a(bundle);
                                if (vVar.f12911H == aVar3) {
                                    vVar.f(kVarA);
                                }
                                if (vVar.f12911H == aVar3) {
                                    vVar.f12912L = true;
                                    int size = arrayList.size();
                                    for (int i13 = 0; i13 < size; i13++) {
                                        arrayList.get(i13).a(vVar.f12911H);
                                    }
                                    h hVar = vVar.f12798e;
                                    if (hVar != null) {
                                        a aVar4 = vVar.f12911H;
                                        int i14 = aVar4.f12921d;
                                        aVar4.f12921d = 1 + i14;
                                        aVar4.b(10, i14, 0, hVar.f12792a, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        break;
                    case 3:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle2 = (Bundle) obj;
                            m.c cVar2 = sparseArray.get(i11);
                            if (cVar2 != null) {
                                sparseArray.remove(i11);
                                cVar2.b(bundle2);
                                return;
                            }
                        }
                        break;
                    case 4:
                        if (obj == null || (obj instanceof Bundle)) {
                            if (bundlePeekData != null) {
                                bundlePeekData.getString("error");
                            }
                            Bundle bundle3 = (Bundle) obj;
                            m.c cVar3 = sparseArray.get(i11);
                            if (cVar3 != null) {
                                sparseArray.remove(i11);
                                cVar3.a(bundle3);
                                return;
                            }
                        }
                        break;
                    case 5:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle4 = (Bundle) obj;
                            if (aVar3.f12923f != 0) {
                                k kVarA2 = k.a(bundle4);
                                if (vVar.f12911H == aVar3) {
                                    vVar.f(kVarA2);
                                    return;
                                }
                                return;
                            }
                        }
                        break;
                    case 6:
                        if (obj instanceof Bundle) {
                            Bundle bundle5 = (Bundle) obj;
                            m.c cVar4 = sparseArray.get(i11);
                            if (bundle5 == null || !bundle5.containsKey("routeId")) {
                                cVar4.a(bundle5);
                            } else {
                                sparseArray.remove(i11);
                                cVar4.b(bundle5);
                            }
                        }
                        break;
                    case 7:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle6 = (Bundle) obj;
                            if (aVar3.f12923f != 0) {
                                Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                g gVar = bundle7 != null ? new g(bundle7) : null;
                                ArrayList<Bundle> parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                ArrayList arrayList2 = new ArrayList();
                                for (Bundle bundle8 : parcelableArrayList) {
                                    if (bundle8 == null) {
                                        aVar = null;
                                    } else {
                                        Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                        aVar = new i.b.a(bundle9 != null ? new g(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                    }
                                    arrayList2.add(aVar);
                                }
                                if (vVar.f12911H == aVar3) {
                                    for (b bVar3 : arrayList) {
                                        if (bVar3.b() == i12) {
                                            bVar2 = bVar3;
                                            if (bVar2 instanceof e) {
                                                ((e) bVar2).l(gVar, arrayList2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    if (bVar2 instanceof e) {
                                        ((e) bVar2).l(gVar, arrayList2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        break;
                    case 8:
                        if (vVar.f12911H == aVar3) {
                            for (b bVar4 : arrayList) {
                                if (bVar4.b() == i12) {
                                    bVar2 = bVar4;
                                    bVar = vVar.f12913M;
                                    if (bVar != null && (bVar2 instanceof i.e)) {
                                        eVar = (i.e) bVar2;
                                        aVar2 = ((w) bVar.f1595b).f12949b;
                                        if (aVar2.f12721e == eVar) {
                                            aVar2.l(aVar2.c(), 2, true);
                                        }
                                    }
                                    if (bVar2 != null) {
                                        arrayList.remove(bVar2);
                                        bVar2.c();
                                        vVar.l();
                                    }
                                    break;
                                }
                            }
                            bVar = vVar.f12913M;
                            if (bVar != null) {
                                eVar = (i.e) bVar2;
                                aVar2 = ((w) bVar.f1595b).f12949b;
                                if (aVar2.f12721e == eVar) {
                                    aVar2.l(aVar2.c(), 2, true);
                                }
                            }
                            if (bVar2 != null) {
                                arrayList.remove(bVar2);
                                bVar2.c();
                                vVar.l();
                            }
                        }
                        break;
                }
                int i15 = v.f12910Q;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends i.b implements b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f12929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final i.f f12930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f12931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f12932i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f12933j;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public a f12935m;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12934k = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f12936n = -1;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends m.c {
            public a() {
            }

            @Override // N4.m.c
            public final void a(Bundle bundle) {
                Objects.toString(bundle);
            }

            @Override // N4.m.c
            public final void b(Bundle bundle) {
                String string = bundle.getString("groupableTitle");
                e eVar = e.this;
                eVar.f12931h = string;
                eVar.f12932i = bundle.getString("transferableTitle");
            }
        }

        public e(String str, i.f fVar) {
            this.f12929f = str;
            this.f12930g = fVar;
        }

        @Override // N4.v.b
        public final void a(a aVar) {
            a aVar2 = new a();
            this.f12935m = aVar;
            int i10 = aVar.f12922e;
            aVar.f12922e = i10 + 1;
            int i11 = aVar.f12921d;
            aVar.f12921d = i11 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", this.f12929f);
            bundle.putParcelable("routeControllerOptions", this.f12930g.f12815a);
            aVar.b(11, i11, i10, null, bundle);
            aVar.f12925h.put(i11, aVar2);
            this.f12936n = i10;
            if (this.f12933j) {
                aVar.a(i10);
                int i12 = this.f12934k;
                if (i12 >= 0) {
                    aVar.c(this.f12936n, i12);
                    this.f12934k = -1;
                }
                int i13 = this.l;
                if (i13 != 0) {
                    aVar.d(this.f12936n, i13);
                    this.l = 0;
                }
            }
        }

        @Override // N4.v.b
        public final int b() {
            return this.f12936n;
        }

        @Override // N4.v.b
        public final void c() {
            a aVar = this.f12935m;
            if (aVar != null) {
                int i10 = this.f12936n;
                int i11 = aVar.f12921d;
                aVar.f12921d = i11 + 1;
                aVar.b(4, i11, i10, null, null);
                this.f12935m = null;
                this.f12936n = 0;
            }
        }

        @Override // N4.i.e
        public final void d() {
            v vVar = v.this;
            vVar.l.remove(this);
            c();
            vVar.l();
        }

        @Override // N4.i.e
        public final void e() {
            this.f12933j = true;
            a aVar = this.f12935m;
            if (aVar != null) {
                aVar.a(this.f12936n);
            }
        }

        @Override // N4.i.e
        public final void f(int i10) {
            a aVar = this.f12935m;
            if (aVar != null) {
                aVar.c(this.f12936n, i10);
            } else {
                this.f12934k = i10;
                this.l = 0;
            }
        }

        @Override // N4.i.e
        public final void g() {
            h(0);
        }

        @Override // N4.i.e
        public final void h(int i10) {
            this.f12933j = false;
            a aVar = this.f12935m;
            if (aVar != null) {
                int i11 = this.f12936n;
                Bundle bundleB = F9.f.b(i10, "unselectReason");
                int i12 = aVar.f12921d;
                aVar.f12921d = i12 + 1;
                aVar.b(6, i12, i11, null, bundleB);
            }
        }

        @Override // N4.i.e
        public final void i(int i10) {
            a aVar = this.f12935m;
            if (aVar != null) {
                aVar.d(this.f12936n, i10);
            } else {
                this.l += i10;
            }
        }

        @Override // N4.i.b
        public final String j() {
            return this.f12931h;
        }

        @Override // N4.i.b
        public final String k() {
            return this.f12932i;
        }

        @Override // N4.i.b
        public final void m(String str) {
            a aVar = this.f12935m;
            if (aVar != null) {
                int i10 = this.f12936n;
                Bundle bundleD = F9.g.d("memberRouteId", str);
                int i11 = aVar.f12921d;
                aVar.f12921d = i11 + 1;
                aVar.b(12, i11, i10, null, bundleD);
            }
        }

        @Override // N4.i.b
        public final void n(String str) {
            a aVar = this.f12935m;
            if (aVar != null) {
                int i10 = this.f12936n;
                Bundle bundleD = F9.g.d("memberRouteId", str);
                int i11 = aVar.f12921d;
                aVar.f12921d = i11 + 1;
                aVar.b(13, i11, i10, null, bundleD);
            }
        }

        @Override // N4.i.b
        public final void o(ArrayList arrayList) {
            a aVar = this.f12935m;
            if (aVar != null) {
                int i10 = this.f12936n;
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("memberRouteIds", new ArrayList<>(arrayList));
                int i11 = aVar.f12921d;
                aVar.f12921d = i11 + 1;
                aVar.b(14, i11, i10, null, bundle);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class f extends i.e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f12940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i.f f12941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f12942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12943e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12944f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f12945g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12946h;

        public f(String str, String str2, i.f fVar) {
            this.f12939a = str;
            this.f12940b = str2;
            this.f12941c = fVar;
        }

        @Override // N4.v.b
        public final void a(a aVar) {
            this.f12945g = aVar;
            int i10 = aVar.f12922e;
            aVar.f12922e = i10 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("routeId", this.f12939a);
            bundle.putString("routeGroupId", this.f12940b);
            bundle.putParcelable("routeControllerOptions", this.f12941c.f12815a);
            int i11 = aVar.f12921d;
            aVar.f12921d = i11 + 1;
            aVar.b(3, i11, i10, null, bundle);
            this.f12946h = i10;
            if (this.f12942d) {
                aVar.a(i10);
                int i12 = this.f12943e;
                if (i12 >= 0) {
                    aVar.c(this.f12946h, i12);
                    this.f12943e = -1;
                }
                int i13 = this.f12944f;
                if (i13 != 0) {
                    aVar.d(this.f12946h, i13);
                    this.f12944f = 0;
                }
            }
        }

        @Override // N4.v.b
        public final int b() {
            return this.f12946h;
        }

        @Override // N4.v.b
        public final void c() {
            a aVar = this.f12945g;
            if (aVar != null) {
                int i10 = this.f12946h;
                int i11 = aVar.f12921d;
                aVar.f12921d = i11 + 1;
                aVar.b(4, i11, i10, null, null);
                this.f12945g = null;
                this.f12946h = 0;
            }
        }

        @Override // N4.i.e
        public final void d() {
            v vVar = v.this;
            vVar.l.remove(this);
            c();
            vVar.l();
        }

        @Override // N4.i.e
        public final void e() {
            this.f12942d = true;
            a aVar = this.f12945g;
            if (aVar != null) {
                aVar.a(this.f12946h);
            }
        }

        @Override // N4.i.e
        public final void f(int i10) {
            a aVar = this.f12945g;
            if (aVar != null) {
                aVar.c(this.f12946h, i10);
            } else {
                this.f12943e = i10;
                this.f12944f = 0;
            }
        }

        @Override // N4.i.e
        public final void g() {
            h(0);
        }

        @Override // N4.i.e
        public final void h(int i10) {
            this.f12942d = false;
            a aVar = this.f12945g;
            if (aVar != null) {
                int i11 = this.f12946h;
                Bundle bundleB = F9.f.b(i10, "unselectReason");
                int i12 = aVar.f12921d;
                aVar.f12921d = i12 + 1;
                aVar.b(6, i12, i11, null, bundleB);
            }
        }

        @Override // N4.i.e
        public final void i(int i10) {
            a aVar = this.f12945g;
            if (aVar != null) {
                aVar.d(this.f12946h, i10);
            } else {
                this.f12944f += i10;
            }
        }
    }

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public v(Context context, ComponentName componentName) {
        super(context, new i.d(componentName));
        this.l = new ArrayList<>();
        this.f12914j = componentName;
        this.f12915k = new c();
    }

    @Override // N4.i
    public final i.b a(String str, i.f fVar) {
        if (str == null) {
            throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
        }
        k kVar = this.f12800g;
        if (kVar == null) {
            return null;
        }
        List<g> list = kVar.f12820a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).d().equals(str)) {
                e eVar = new e(str, fVar);
                this.l.add(eVar);
                if (this.f12912L) {
                    eVar.a(this.f12911H);
                }
                l();
                return eVar;
            }
        }
        return null;
    }

    @Override // N4.i
    public final i.e c(String str, i.f fVar) {
        if (str != null) {
            return i(str, null, fVar);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // N4.i
    public final i.e d(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return i(str, str2, i.f.f12814b);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    @Override // N4.i
    public final void e(h hVar) {
        if (this.f12912L) {
            a aVar = this.f12911H;
            int i10 = aVar.f12921d;
            aVar.f12921d = i10 + 1;
            aVar.b(10, i10, 0, hVar != null ? hVar.f12792a : null, null);
        }
        l();
    }

    public final void h() {
        if (this.f12917y) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.f12914j);
        try {
            this.f12917y = this.f12794a.bindService(intent, this, 4097);
        } catch (SecurityException unused) {
        }
    }

    public final f i(String str, String str2, i.f fVar) {
        k kVar = this.f12800g;
        if (kVar == null) {
            return null;
        }
        List<g> list = kVar.f12820a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).d().equals(str)) {
                f fVar2 = new f(str, str2, fVar);
                this.l.add(fVar2);
                if (this.f12912L) {
                    fVar2.a(this.f12911H);
                }
                l();
                return fVar2;
            }
        }
        return null;
    }

    public final void j() {
        if (this.f12911H != null) {
            f(null);
            this.f12912L = false;
            ArrayList<b> arrayList = this.l;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).c();
            }
            a aVar = this.f12911H;
            aVar.b(2, 0, 0, null, null);
            aVar.f12919b.f12928a.clear();
            aVar.f12918a.getBinder().unlinkToDeath(aVar, 0);
            v.this.f12915k.post(new u(aVar));
            this.f12911H = null;
        }
    }

    public final void k() {
        if (this.f12917y) {
            this.f12917y = false;
            j();
            try {
                this.f12794a.unbindService(this);
            } catch (IllegalArgumentException unused) {
                toString();
            }
        }
    }

    public final void l() {
        if (!this.f12916x || (this.f12798e == null && this.l.isEmpty())) {
            k();
        } else {
            h();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f12917y) {
            j();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        a aVar = new a(messenger);
                        int i10 = aVar.f12921d;
                        aVar.f12921d = i10 + 1;
                        aVar.f12924g = i10;
                        if (aVar.b(1, i10, 4, null, null)) {
                            try {
                                aVar.f12918a.getBinder().linkToDeath(aVar, 0);
                                this.f12911H = aVar;
                                return;
                            } catch (RemoteException unused) {
                                aVar.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            toString();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j();
    }

    public final String toString() {
        return "Service connection " + this.f12914j.flattenToShortString();
    }
}
