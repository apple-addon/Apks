package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.play_billing.C17307C;
import p039Bh.C0404b;
import p868s6.C23058b;
import p868s6.C23072p;
import p868s6.InterfaceC23059c;
import p868s6.InterfaceC23060d;
import p868s6.InterfaceC23066j;
import p868s6.InterfaceC23069m;
import p868s6.InterfaceC23070n;

/* JADX INFO: renamed from: com.android.billingclient.api.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10473a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public volatile C0404b f38211a;

        /* JADX INFO: renamed from: b */
        public final Context f38212b;

        /* JADX INFO: renamed from: c */
        public volatile InterfaceC23070n f38213c;

        public /* synthetic */ a(Context context) {
            this.f38212b = context;
        }

        /* JADX INFO: renamed from: a */
        public final C10474b m15003a() {
            Context context = this.f38212b;
            if (this.f38213c == null) {
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f38211a == null) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            this.f38211a.getClass();
            if (this.f38213c == null) {
                C0404b c0404b = this.f38211a;
                return m15004b() ? new C10480h(c0404b, context, this) : new C10474b(c0404b, context, this);
            }
            C0404b c0404b2 = this.f38211a;
            InterfaceC23070n interfaceC23070n = this.f38213c;
            return m15004b() ? new C10480h(c0404b2, context, interfaceC23070n, this) : new C10474b(c0404b2, context, interfaceC23070n, this);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m15004b() {
            try {
                Context context = this.f38212b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception unused) {
                C17307C.m21795h("BillingClient");
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo14997a(C23058b c23058b, InterfaceC23059c interfaceC23059c);

    /* JADX INFO: renamed from: b */
    public abstract void mo14998b();

    /* JADX INFO: renamed from: c */
    public abstract C10476d mo14999c(Activity activity, C10475c c10475c);

    /* JADX INFO: renamed from: d */
    public abstract void mo15000d(C10478f c10478f, InterfaceC23066j interfaceC23066j);

    /* JADX INFO: renamed from: e */
    public abstract void mo15001e(C23072p c23072p, InterfaceC23069m interfaceC23069m);

    /* JADX INFO: renamed from: f */
    public abstract void mo15002f(InterfaceC23060d interfaceC23060d);
}
