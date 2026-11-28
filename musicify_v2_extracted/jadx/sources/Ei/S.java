package Ei;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.util.List;
import java.util.Objects;
import p038be.C3116e;
import p146ge.C5001j;
import p202ja.C5107c;
import p245le.InterfaceC5409n;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements Jd.b, InterfaceC5409n, p396t6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3422d;

    public /* synthetic */ S(Object obj, Object obj2, Object obj3, int i10) {
        this.f3419a = i10;
        this.f3420b = obj;
        this.f3421c = obj2;
        this.f3422d = obj3;
    }

    @Override // p396t6.b
    public void A() {
        int i10 = com.apple.android.music.navigation.deeplink.z.f45641b;
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60737d, Boolean.TRUE);
        ((U5.G) this.f3421c).invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        Ve.l lVar = (Ve.l) obj2;
        p146ge.K k10 = (p146ge.K) obj;
        C5538m.j("Not active connection", ((p038be.Q) this.f3420b).f35938G != 1);
        if (((C3116e.d) this.f3421c) != null) {
            C5001j c5001j = (C5001j) k10.z();
            p227ke.c cVarA = C4498s2.a();
            Parcel parcelS = c5001j.s();
            parcelS.writeString((String) this.f3422d);
            C4369c0.b(parcelS, cVarA);
            c5001j.M3(parcelS, 12);
        }
        lVar.b(null);
    }

    @Override // Zh.a
    public Object get() {
        return new Nd.d((Context) ((Jd.c) this.f3420b).f9321a, (Od.d) ((Zh.a) this.f3421c).get(), (Nd.e) ((N) this.f3422d).get());
    }

    public String toString() {
        switch (this.f3419a) {
            case 2:
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.f3420b;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                String str = (String) this.f3421c;
                if (str != null) {
                    sb2.append(" action=");
                    sb2.append(str);
                }
                String str2 = (String) this.f3422d;
                if (str2 != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str2);
                }
                sb2.append(" }");
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return string;
            default:
                return super.toString();
        }
    }

    @Override // p396t6.b
    public void u(int i10) {
        Uri uri;
        Object objA;
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60737d, Boolean.TRUE);
        p396t6.a aVar = (p396t6.a) this.f3420b;
        if (i10 == 0) {
            com.apple.android.music.navigation.deeplink.z zVar = (com.apple.android.music.navigation.deeplink.z) this.f3422d;
            try {
                Bundle bundle = (Bundle) aVar.h1().f12486a;
                int i11 = com.apple.android.music.navigation.deeplink.z.f45641b;
                bundle.getString("install_version");
                bundle.getBoolean("google_play_instant");
                bundle.getString("install_referrer");
                objA = com.apple.android.music.navigation.deeplink.z.a(zVar, bundle.getString("install_referrer"));
            } catch (Throwable th2) {
                objA = p020ai.r.a(th2);
            }
            if (p020ai.q.a(objA) != null) {
                int i12 = com.apple.android.music.navigation.deeplink.z.f45641b;
            }
            if (objA instanceof ai.q.a) {
                objA = null;
            }
            uri = (Uri) objA;
        } else {
            int i13 = com.apple.android.music.navigation.deeplink.z.f45641b;
            uri = null;
        }
        int i14 = com.apple.android.music.navigation.deeplink.z.f45641b;
        Objects.toString(uri);
        aVar.f76103b = 3;
        if (aVar.f76106e != null) {
            Log.isLoggable("InstallReferrerClient", 2);
            aVar.f76104c.unbindService(aVar.f76106e);
            aVar.f76106e = null;
        }
        aVar.f76105d = null;
        ((U5.G) this.f3421c).invoke(uri);
    }

    public S(InterfaceC1076i classifierDescriptor, List arguments, S s10) {
        this.f3419a = 0;
        kotlin.jvm.internal.l.g(classifierDescriptor, "classifierDescriptor");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        this.f3420b = classifierDescriptor;
        this.f3421c = arguments;
        this.f3422d = s10;
    }
}
