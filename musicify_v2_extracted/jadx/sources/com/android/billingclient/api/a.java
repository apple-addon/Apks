package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.play_billing.C;
import p377s6.C6258b;
import p377s6.C6272p;
import p377s6.InterfaceC6259c;
import p377s6.InterfaceC6260d;
import p377s6.InterfaceC6266j;
import p377s6.InterfaceC6269m;
import p377s6.InterfaceC6270n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0456a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Bh.b f37622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f37623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile InterfaceC6270n f37624c;

        public /* synthetic */ C0456a(Context context) {
            this.f37623b = context;
        }

        public final b a() {
            Context context = this.f37623b;
            if (this.f37624c == null) {
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f37622a == null) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            this.f37622a.getClass();
            if (this.f37624c == null) {
                Bh.b bVar = this.f37622a;
                return b() ? new h(bVar, context, this) : new b(bVar, context, this);
            }
            Bh.b bVar2 = this.f37622a;
            InterfaceC6270n interfaceC6270n = this.f37624c;
            return b() ? new h(bVar2, context, interfaceC6270n, this) : new b(bVar2, context, interfaceC6270n, this);
        }

        public final boolean b() {
            try {
                Context context = this.f37623b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception unused) {
                C.h("BillingClient");
                return false;
            }
        }
    }

    public abstract void a(C6258b c6258b, InterfaceC6259c interfaceC6259c);

    public abstract void b();

    public abstract d c(Activity activity, c cVar);

    public abstract void d(f fVar, InterfaceC6266j interfaceC6266j);

    public abstract void e(C6272p c6272p, InterfaceC6269m interfaceC6269m);

    public abstract void f(InterfaceC6260d interfaceC6260d);
}
