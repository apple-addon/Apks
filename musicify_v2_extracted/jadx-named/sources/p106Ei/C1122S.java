package p106Ei;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import be.C9969Q;
import be.C9986e;
import com.apple.android.music.navigation.deeplink.C13418z;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import ge.C18730K;
import ge.C18740j;
import java.util.List;
import java.util.Objects;
import ke.C19922c;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p286Nd.AbstractC3975e;
import p286Nd.C3974d;
import p307Od.InterfaceC4473d;
import p424U5.C6623G;
import p452Ve.C7202l;
import p535Zh.InterfaceC8343a;
import p712ja.C19422c;
import p750le.InterfaceC20374n;
import p879t6.C23289a;
import p879t6.InterfaceC23290b;

/* JADX INFO: renamed from: Ei.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1122S implements InterfaceC2864b, InterfaceC20374n, InterfaceC23290b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3427a;

    /* JADX INFO: renamed from: b */
    public final Object f3428b;

    /* JADX INFO: renamed from: c */
    public final Object f3429c;

    /* JADX INFO: renamed from: d */
    public final Object f3430d;

    public /* synthetic */ C1122S(Object obj, Object obj2, Object obj3, int i10) {
        this.f3427a = i10;
        this.f3428b = obj;
        this.f3429c = obj2;
        this.f3430d = obj3;
    }

    @Override // p879t6.InterfaceC23290b
    /* JADX INFO: renamed from: A */
    public void mo1841A() {
        int i10 = C13418z.f46890b;
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62317d, Boolean.TRUE);
        ((C6623G) this.f3429c).invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C7202l c7202l = (C7202l) obj2;
        C18730K c18730k = (C18730K) obj;
        C20856m.m27429j("Not active connection", ((C9969Q) this.f3428b).f36493G != 1);
        if (((C9986e.d) this.f3429c) != null) {
            C18740j c18740j = (C18740j) c18730k.m27411z();
            C19922c c19922cM20649a = C16863s2.m20649a();
            Parcel parcelM20487s = c18740j.m20487s();
            parcelM20487s.writeString((String) this.f3430d);
            C16717c0.m20495b(parcelM20487s, c19922cM20649a);
            c18740j.m20485M3(parcelM20487s, 12);
        }
        c7202l.m9686b(null);
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        return new C3974d((Context) ((C2865c) this.f3428b).f9433a, (InterfaceC4473d) ((InterfaceC8343a) this.f3429c).get(), (AbstractC3975e) ((C1118N) this.f3430d).get());
    }

    public String toString() {
        switch (this.f3427a) {
            case 2:
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f3428b;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                String str = (String) this.f3429c;
                if (str != null) {
                    sb2.append(" action=");
                    sb2.append(str);
                }
                String str2 = (String) this.f3430d;
                if (str2 != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str2);
                }
                sb2.append(" }");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            default:
                return super.toString();
        }
    }

    @Override // p879t6.InterfaceC23290b
    /* JADX INFO: renamed from: u */
    public void mo1842u(int i10) {
        Uri uri;
        Object objM11033a;
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62317d, Boolean.TRUE);
        C23289a c23289a = (C23289a) this.f3428b;
        if (i10 == 0) {
            C13418z c13418z = (C13418z) this.f3430d;
            try {
                Bundle bundle = (Bundle) c23289a.m29601h1().f12639a;
                int i11 = C13418z.f46890b;
                bundle.getString("install_version");
                bundle.getBoolean("google_play_instant");
                bundle.getString("install_referrer");
                objM11033a = C13418z.m16996a(c13418z, bundle.getString("install_referrer"));
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            if (C8540q.m11032a(objM11033a) != null) {
                int i12 = C13418z.f46890b;
            }
            if (objM11033a instanceof C8540q.a) {
                objM11033a = null;
            }
            uri = (Uri) objM11033a;
        } else {
            int i13 = C13418z.f46890b;
            uri = null;
        }
        int i14 = C13418z.f46890b;
        Objects.toString(uri);
        c23289a.f77848b = 3;
        if (c23289a.f77851e != null) {
            Log.isLoggable("InstallReferrerClient", 2);
            c23289a.f77849c.unbindService(c23289a.f77851e);
            c23289a.f77851e = null;
        }
        c23289a.f77850d = null;
        ((C6623G) this.f3429c).invoke(uri);
    }

    public C1122S(InterfaceC1146i classifierDescriptor, List arguments, C1122S c1122s) {
        this.f3427a = 0;
        C19981l.m26525g(classifierDescriptor, "classifierDescriptor");
        C19981l.m26525g(arguments, "arguments");
        this.f3428b = classifierDescriptor;
        this.f3429c = arguments;
        this.f3430d = c1122s;
    }
}
