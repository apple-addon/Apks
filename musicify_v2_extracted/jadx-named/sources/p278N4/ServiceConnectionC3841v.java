package p278N4;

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
import p046C2.C0476b;
import p118F9.C1360f;
import p118F9.C1361g;

/* JADX INFO: renamed from: N4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC3841v extends AbstractC3828i implements ServiceConnection {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f13071Q = 0;

    /* JADX INFO: renamed from: H */
    public a f13072H;

    /* JADX INFO: renamed from: L */
    public boolean f13073L;

    /* JADX INFO: renamed from: M */
    public C0476b f13074M;

    /* JADX INFO: renamed from: j */
    public final ComponentName f13075j;

    /* JADX INFO: renamed from: k */
    public final c f13076k;

    /* JADX INFO: renamed from: l */
    public final ArrayList<b> f13077l;

    /* JADX INFO: renamed from: x */
    public boolean f13078x;

    /* JADX INFO: renamed from: y */
    public boolean f13079y;

    /* JADX INFO: renamed from: N4.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final Messenger f13080a;

        /* JADX INFO: renamed from: b */
        public final d f13081b;

        /* JADX INFO: renamed from: c */
        public final Messenger f13082c;

        /* JADX INFO: renamed from: f */
        public int f13085f;

        /* JADX INFO: renamed from: g */
        public int f13086g;

        /* JADX INFO: renamed from: d */
        public int f13083d = 1;

        /* JADX INFO: renamed from: e */
        public int f13084e = 1;

        /* JADX INFO: renamed from: h */
        public final SparseArray<C3832m.c> f13087h = new SparseArray<>();

        /* JADX INFO: renamed from: N4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC25987a implements Runnable {
            public RunnableC25987a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                ServiceConnectionC3841v serviceConnectionC3841v = ServiceConnectionC3841v.this;
                if (serviceConnectionC3841v.f13072H == aVar) {
                    serviceConnectionC3841v.m5930j();
                }
            }
        }

        public a(Messenger messenger) {
            this.f13080a = messenger;
            d dVar = new d(this);
            this.f13081b = dVar;
            this.f13082c = new Messenger(dVar);
        }

        /* JADX INFO: renamed from: a */
        public final void m5933a(int i10) {
            int i11 = this.f13083d;
            this.f13083d = i11 + 1;
            m5934b(5, i11, i10, null, null);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5934b(int i10, int i11, int i12, Bundle bundle, Bundle bundle2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = i11;
            messageObtain.arg2 = i12;
            messageObtain.obj = bundle;
            messageObtain.setData(bundle2);
            messageObtain.replyTo = this.f13082c;
            try {
                this.f13080a.send(messageObtain);
                return true;
            } catch (DeadObjectException | RemoteException unused) {
                return false;
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ServiceConnectionC3841v serviceConnectionC3841v = ServiceConnectionC3841v.this;
            serviceConnectionC3841v.f13076k.post(new RunnableC25987a());
        }

        /* JADX INFO: renamed from: c */
        public final void m5935c(int i10, int i11) {
            Bundle bundleM2287b = C1360f.m2287b(i11, "volume");
            int i12 = this.f13083d;
            this.f13083d = i12 + 1;
            m5934b(7, i12, i10, null, bundleM2287b);
        }

        /* JADX INFO: renamed from: d */
        public final void m5936d(int i10, int i11) {
            Bundle bundleM2287b = C1360f.m2287b(i11, "volume");
            int i12 = this.f13083d;
            this.f13083d = i12 + 1;
            m5934b(8, i12, i10, null, bundleM2287b);
        }
    }

    /* JADX INFO: renamed from: N4.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5937a(a aVar);

        /* JADX INFO: renamed from: b */
        int mo5938b();

        /* JADX INFO: renamed from: c */
        void mo5939c();
    }

    /* JADX INFO: renamed from: N4.v$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Handler {
    }

    /* JADX INFO: renamed from: N4.v$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a> f13090a;

        public d(a aVar) {
            this.f13090a = new WeakReference<>(aVar);
        }

        /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x0058  */
        /* JADX WARN: Code duplicated, block: B:23:0x0062  */
        /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            AbstractC3828i.b.a aVar;
            C0476b c0476b;
            AbstractC3828i.e eVar;
            C3820a c3820a;
            a aVar2 = this.f13090a.get();
            if (aVar2 != null) {
                int i10 = message.what;
                int i11 = message.arg1;
                int i12 = message.arg2;
                Object obj = message.obj;
                Bundle bundlePeekData = message.peekData();
                SparseArray<C3832m.c> sparseArray = aVar2.f13087h;
                ServiceConnectionC3841v serviceConnectionC3841v = ServiceConnectionC3841v.this;
                b bVar = null;
                ArrayList<b> arrayList = serviceConnectionC3841v.f13077l;
                switch (i10) {
                    case 0:
                        if (i11 == aVar2.f13086g) {
                            aVar2.f13086g = 0;
                            if (serviceConnectionC3841v.f13072H == aVar2) {
                                serviceConnectionC3841v.m5931k();
                            }
                        }
                        C3832m.c cVar = sparseArray.get(i11);
                        if (cVar != null) {
                            sparseArray.remove(i11);
                            cVar.mo5891a(null);
                            return;
                        }
                        return;
                    case 1:
                        return;
                    case 2:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle = (Bundle) obj;
                            if (aVar2.f13085f == 0 && i11 == aVar2.f13086g && i12 >= 1) {
                                aVar2.f13086g = 0;
                                aVar2.f13085f = i12;
                                C3830k c3830kM5872a = C3830k.m5872a(bundle);
                                if (serviceConnectionC3841v.f13072H == aVar2) {
                                    serviceConnectionC3841v.m5864f(c3830kM5872a);
                                }
                                if (serviceConnectionC3841v.f13072H == aVar2) {
                                    serviceConnectionC3841v.f13073L = true;
                                    int size = arrayList.size();
                                    for (int i13 = 0; i13 < size; i13++) {
                                        arrayList.get(i13).mo5937a(serviceConnectionC3841v.f13072H);
                                    }
                                    C3827h c3827h = serviceConnectionC3841v.f12956e;
                                    if (c3827h != null) {
                                        a aVar3 = serviceConnectionC3841v.f13072H;
                                        int i14 = aVar3.f13083d;
                                        aVar3.f13083d = 1 + i14;
                                        aVar3.m5934b(10, i14, 0, c3827h.f12950a, null);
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
                            C3832m.c cVar2 = sparseArray.get(i11);
                            if (cVar2 != null) {
                                sparseArray.remove(i11);
                                cVar2.mo5892b(bundle2);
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
                            C3832m.c cVar3 = sparseArray.get(i11);
                            if (cVar3 != null) {
                                sparseArray.remove(i11);
                                cVar3.mo5891a(bundle3);
                                return;
                            }
                        }
                        break;
                    case 5:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle4 = (Bundle) obj;
                            if (aVar2.f13085f != 0) {
                                C3830k c3830kM5872a2 = C3830k.m5872a(bundle4);
                                if (serviceConnectionC3841v.f13072H == aVar2) {
                                    serviceConnectionC3841v.m5864f(c3830kM5872a2);
                                    return;
                                }
                                return;
                            }
                        }
                        break;
                    case 6:
                        if (obj instanceof Bundle) {
                            Bundle bundle5 = (Bundle) obj;
                            C3832m.c cVar4 = sparseArray.get(i11);
                            if (bundle5 == null || !bundle5.containsKey("routeId")) {
                                cVar4.mo5891a(bundle5);
                            } else {
                                sparseArray.remove(i11);
                                cVar4.mo5892b(bundle5);
                            }
                        }
                        break;
                    case 7:
                        if (obj == null || (obj instanceof Bundle)) {
                            Bundle bundle6 = (Bundle) obj;
                            if (aVar2.f13085f != 0) {
                                Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                C3826g c3826g = bundle7 != null ? new C3826g(bundle7) : null;
                                ArrayList<Bundle> parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                ArrayList arrayList2 = new ArrayList();
                                for (Bundle bundle8 : parcelableArrayList) {
                                    if (bundle8 == null) {
                                        aVar = null;
                                    } else {
                                        Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                        aVar = new AbstractC3828i.b.a(bundle9 != null ? new C3826g(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                    }
                                    arrayList2.add(aVar);
                                }
                                if (serviceConnectionC3841v.f13072H == aVar2) {
                                    for (b bVar2 : arrayList) {
                                        if (bVar2.mo5938b() == i12) {
                                            bVar = bVar2;
                                            if (bVar instanceof e) {
                                                ((e) bVar).m5868l(c3826g, arrayList2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    if (bVar instanceof e) {
                                        ((e) bVar).m5868l(c3826g, arrayList2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        break;
                    case 8:
                        if (serviceConnectionC3841v.f13072H == aVar2) {
                            for (b bVar3 : arrayList) {
                                if (bVar3.mo5938b() == i12) {
                                    bVar = bVar3;
                                    c0476b = serviceConnectionC3841v.f13074M;
                                    if (c0476b != null && (bVar instanceof AbstractC3828i.e)) {
                                        eVar = (AbstractC3828i.e) bVar;
                                        c3820a = ((C3842w) c0476b.f1588b).f13112b;
                                        if (c3820a.f12875e == eVar) {
                                            c3820a.m5828l(c3820a.m5819c(), 2, true);
                                        }
                                    }
                                    if (bVar != null) {
                                        arrayList.remove(bVar);
                                        bVar.mo5939c();
                                        serviceConnectionC3841v.m5932l();
                                    }
                                    break;
                                }
                            }
                            c0476b = serviceConnectionC3841v.f13074M;
                            if (c0476b != null) {
                                eVar = (AbstractC3828i.e) bVar;
                                c3820a = ((C3842w) c0476b.f1588b).f13112b;
                                if (c3820a.f12875e == eVar) {
                                    c3820a.m5828l(c3820a.m5819c(), 2, true);
                                }
                            }
                            if (bVar != null) {
                                arrayList.remove(bVar);
                                bVar.mo5939c();
                                serviceConnectionC3841v.m5932l();
                            }
                        }
                        break;
                }
                int i15 = ServiceConnectionC3841v.f13071Q;
            }
        }
    }

    /* JADX INFO: renamed from: N4.v$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends AbstractC3828i.b implements b {

        /* JADX INFO: renamed from: f */
        public final String f13091f;

        /* JADX INFO: renamed from: g */
        public final AbstractC3828i.f f13092g;

        /* JADX INFO: renamed from: h */
        public String f13093h;

        /* JADX INFO: renamed from: i */
        public String f13094i;

        /* JADX INFO: renamed from: j */
        public boolean f13095j;

        /* JADX INFO: renamed from: l */
        public int f13097l;

        /* JADX INFO: renamed from: m */
        public a f13098m;

        /* JADX INFO: renamed from: k */
        public int f13096k = -1;

        /* JADX INFO: renamed from: n */
        public int f13099n = -1;

        /* JADX INFO: renamed from: N4.v$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends C3832m.c {
            public a() {
            }

            @Override // p278N4.C3832m.c
            /* JADX INFO: renamed from: a */
            public final void mo5891a(Bundle bundle) {
                Objects.toString(bundle);
            }

            @Override // p278N4.C3832m.c
            /* JADX INFO: renamed from: b */
            public final void mo5892b(Bundle bundle) {
                String string = bundle.getString("groupableTitle");
                e eVar = e.this;
                eVar.f13093h = string;
                eVar.f13094i = bundle.getString("transferableTitle");
            }
        }

        public e(String str, AbstractC3828i.f fVar) {
            this.f13091f = str;
            this.f13092g = fVar;
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: a */
        public final void mo5937a(a aVar) {
            a aVar2 = new a();
            this.f13098m = aVar;
            int i10 = aVar.f13084e;
            aVar.f13084e = i10 + 1;
            int i11 = aVar.f13083d;
            aVar.f13083d = i11 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", this.f13091f);
            bundle.putParcelable("routeControllerOptions", this.f13092g.f12973a);
            aVar.m5934b(11, i11, i10, null, bundle);
            aVar.f13087h.put(i11, aVar2);
            this.f13099n = i10;
            if (this.f13095j) {
                aVar.m5933a(i10);
                int i12 = this.f13096k;
                if (i12 >= 0) {
                    aVar.m5935c(this.f13099n, i12);
                    this.f13096k = -1;
                }
                int i13 = this.f13097l;
                if (i13 != 0) {
                    aVar.m5936d(this.f13099n, i13);
                    this.f13097l = 0;
                }
            }
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: b */
        public final int mo5938b() {
            return this.f13099n;
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: c */
        public final void mo5939c() {
            a aVar = this.f13098m;
            if (aVar != null) {
                int i10 = this.f13099n;
                int i11 = aVar.f13083d;
                aVar.f13083d = i11 + 1;
                aVar.m5934b(4, i11, i10, null, null);
                this.f13098m = null;
                this.f13099n = 0;
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: d */
        public final void mo5847d() {
            ServiceConnectionC3841v serviceConnectionC3841v = ServiceConnectionC3841v.this;
            serviceConnectionC3841v.f13077l.remove(this);
            mo5939c();
            serviceConnectionC3841v.m5932l();
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: e */
        public final void mo5869e() {
            this.f13095j = true;
            a aVar = this.f13098m;
            if (aVar != null) {
                aVar.m5933a(this.f13099n);
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: f */
        public final void mo5848f(int i10) {
            a aVar = this.f13098m;
            if (aVar != null) {
                aVar.m5935c(this.f13099n, i10);
            } else {
                this.f13096k = i10;
                this.f13097l = 0;
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: g */
        public final void mo5870g() {
            mo5871h(0);
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: h */
        public final void mo5871h(int i10) {
            this.f13095j = false;
            a aVar = this.f13098m;
            if (aVar != null) {
                int i11 = this.f13099n;
                Bundle bundleM2287b = C1360f.m2287b(i10, "unselectReason");
                int i12 = aVar.f13083d;
                aVar.f13083d = i12 + 1;
                aVar.m5934b(6, i12, i11, null, bundleM2287b);
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: i */
        public final void mo5849i(int i10) {
            a aVar = this.f13098m;
            if (aVar != null) {
                aVar.m5936d(this.f13099n, i10);
            } else {
                this.f13097l += i10;
            }
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: j */
        public final String mo5866j() {
            return this.f13093h;
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: k */
        public final String mo5867k() {
            return this.f13094i;
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: m */
        public final void mo5850m(String str) {
            a aVar = this.f13098m;
            if (aVar != null) {
                int i10 = this.f13099n;
                Bundle bundleM2291d = C1361g.m2291d("memberRouteId", str);
                int i11 = aVar.f13083d;
                aVar.f13083d = i11 + 1;
                aVar.m5934b(12, i11, i10, null, bundleM2291d);
            }
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: n */
        public final void mo5851n(String str) {
            a aVar = this.f13098m;
            if (aVar != null) {
                int i10 = this.f13099n;
                Bundle bundleM2291d = C1361g.m2291d("memberRouteId", str);
                int i11 = aVar.f13083d;
                aVar.f13083d = i11 + 1;
                aVar.m5934b(13, i11, i10, null, bundleM2291d);
            }
        }

        @Override // p278N4.AbstractC3828i.b
        /* JADX INFO: renamed from: o */
        public final void mo5852o(ArrayList arrayList) {
            a aVar = this.f13098m;
            if (aVar != null) {
                int i10 = this.f13099n;
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("memberRouteIds", new ArrayList<>(arrayList));
                int i11 = aVar.f13083d;
                aVar.f13083d = i11 + 1;
                aVar.m5934b(14, i11, i10, null, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: N4.v$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends AbstractC3828i.e implements b {

        /* JADX INFO: renamed from: a */
        public final String f13102a;

        /* JADX INFO: renamed from: b */
        public final String f13103b;

        /* JADX INFO: renamed from: c */
        public final AbstractC3828i.f f13104c;

        /* JADX INFO: renamed from: d */
        public boolean f13105d;

        /* JADX INFO: renamed from: e */
        public int f13106e = -1;

        /* JADX INFO: renamed from: f */
        public int f13107f;

        /* JADX INFO: renamed from: g */
        public a f13108g;

        /* JADX INFO: renamed from: h */
        public int f13109h;

        public f(String str, String str2, AbstractC3828i.f fVar) {
            this.f13102a = str;
            this.f13103b = str2;
            this.f13104c = fVar;
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: a */
        public final void mo5937a(a aVar) {
            this.f13108g = aVar;
            int i10 = aVar.f13084e;
            aVar.f13084e = i10 + 1;
            Bundle bundle = new Bundle();
            bundle.putString("routeId", this.f13102a);
            bundle.putString("routeGroupId", this.f13103b);
            bundle.putParcelable("routeControllerOptions", this.f13104c.f12973a);
            int i11 = aVar.f13083d;
            aVar.f13083d = i11 + 1;
            aVar.m5934b(3, i11, i10, null, bundle);
            this.f13109h = i10;
            if (this.f13105d) {
                aVar.m5933a(i10);
                int i12 = this.f13106e;
                if (i12 >= 0) {
                    aVar.m5935c(this.f13109h, i12);
                    this.f13106e = -1;
                }
                int i13 = this.f13107f;
                if (i13 != 0) {
                    aVar.m5936d(this.f13109h, i13);
                    this.f13107f = 0;
                }
            }
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: b */
        public final int mo5938b() {
            return this.f13109h;
        }

        @Override // p278N4.ServiceConnectionC3841v.b
        /* JADX INFO: renamed from: c */
        public final void mo5939c() {
            a aVar = this.f13108g;
            if (aVar != null) {
                int i10 = this.f13109h;
                int i11 = aVar.f13083d;
                aVar.f13083d = i11 + 1;
                aVar.m5934b(4, i11, i10, null, null);
                this.f13108g = null;
                this.f13109h = 0;
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: d */
        public final void mo5847d() {
            ServiceConnectionC3841v serviceConnectionC3841v = ServiceConnectionC3841v.this;
            serviceConnectionC3841v.f13077l.remove(this);
            mo5939c();
            serviceConnectionC3841v.m5932l();
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: e */
        public final void mo5869e() {
            this.f13105d = true;
            a aVar = this.f13108g;
            if (aVar != null) {
                aVar.m5933a(this.f13109h);
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: f */
        public final void mo5848f(int i10) {
            a aVar = this.f13108g;
            if (aVar != null) {
                aVar.m5935c(this.f13109h, i10);
            } else {
                this.f13106e = i10;
                this.f13107f = 0;
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: g */
        public final void mo5870g() {
            mo5871h(0);
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: h */
        public final void mo5871h(int i10) {
            this.f13105d = false;
            a aVar = this.f13108g;
            if (aVar != null) {
                int i11 = this.f13109h;
                Bundle bundleM2287b = C1360f.m2287b(i10, "unselectReason");
                int i12 = aVar.f13083d;
                aVar.f13083d = i12 + 1;
                aVar.m5934b(6, i12, i11, null, bundleM2287b);
            }
        }

        @Override // p278N4.AbstractC3828i.e
        /* JADX INFO: renamed from: i */
        public final void mo5849i(int i10) {
            a aVar = this.f13108g;
            if (aVar != null) {
                aVar.m5936d(this.f13109h, i10);
            } else {
                this.f13107f += i10;
            }
        }
    }

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public ServiceConnectionC3841v(Context context, ComponentName componentName) {
        super(context, new AbstractC3828i.d(componentName));
        this.f13077l = new ArrayList<>();
        this.f13075j = componentName;
        this.f13076k = new c();
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: a */
    public final AbstractC3828i.b mo5839a(String str, AbstractC3828i.f fVar) {
        if (str == null) {
            throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
        }
        C3830k c3830k = this.f12958g;
        if (c3830k == null) {
            return null;
        }
        List<C3826g> list = c3830k.f12978a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).m5856d().equals(str)) {
                e eVar = new e(str, fVar);
                this.f13077l.add(eVar);
                if (this.f13073L) {
                    eVar.mo5937a(this.f13072H);
                }
                m5932l();
                return eVar;
            }
        }
        return null;
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: c */
    public final AbstractC3828i.e mo5863c(String str, AbstractC3828i.f fVar) {
        if (str != null) {
            return m5929i(str, null, fVar);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: d */
    public final AbstractC3828i.e mo5841d(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return m5929i(str, str2, AbstractC3828i.f.f12972b);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    @Override // p278N4.AbstractC3828i
    /* JADX INFO: renamed from: e */
    public final void mo5842e(C3827h c3827h) {
        if (this.f13073L) {
            a aVar = this.f13072H;
            int i10 = aVar.f13083d;
            aVar.f13083d = i10 + 1;
            aVar.m5934b(10, i10, 0, c3827h != null ? c3827h.f12950a : null, null);
        }
        m5932l();
    }

    /* JADX INFO: renamed from: h */
    public final void m5928h() {
        if (this.f13079y) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.f13075j);
        try {
            this.f13079y = this.f12952a.bindService(intent, this, 4097);
        } catch (SecurityException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public final f m5929i(String str, String str2, AbstractC3828i.f fVar) {
        C3830k c3830k = this.f12958g;
        if (c3830k == null) {
            return null;
        }
        List<C3826g> list = c3830k.f12978a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).m5856d().equals(str)) {
                f fVar2 = new f(str, str2, fVar);
                this.f13077l.add(fVar2);
                if (this.f13073L) {
                    fVar2.mo5937a(this.f13072H);
                }
                m5932l();
                return fVar2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m5930j() {
        if (this.f13072H != null) {
            m5864f(null);
            this.f13073L = false;
            ArrayList<b> arrayList = this.f13077l;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).mo5939c();
            }
            a aVar = this.f13072H;
            aVar.m5934b(2, 0, 0, null, null);
            aVar.f13081b.f13090a.clear();
            aVar.f13080a.getBinder().unlinkToDeath(aVar, 0);
            ServiceConnectionC3841v.this.f13076k.post(new RunnableC3840u(aVar));
            this.f13072H = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5931k() {
        if (this.f13079y) {
            this.f13079y = false;
            m5930j();
            try {
                this.f12952a.unbindService(this);
            } catch (IllegalArgumentException unused) {
                toString();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5932l() {
        if (!this.f13078x || (this.f12956e == null && this.f13077l.isEmpty())) {
            m5931k();
        } else {
            m5928h();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f13079y) {
            m5930j();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        a aVar = new a(messenger);
                        int i10 = aVar.f13083d;
                        aVar.f13083d = i10 + 1;
                        aVar.f13086g = i10;
                        if (aVar.m5934b(1, i10, 4, null, null)) {
                            try {
                                aVar.f13080a.getBinder().linkToDeath(aVar, 0);
                                this.f13072H = aVar;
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
        m5930j();
    }

    public final String toString() {
        return "Service connection " + this.f13075j.flattenToShortString();
    }
}
