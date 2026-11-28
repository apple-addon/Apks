package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import ne.C20856m;
import p371Re.C5174M0;
import ve.BinderC23744b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16966F0 extends C16945C0.a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f54874e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f54875f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C16945C0 f54876g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16966F0(C16945C0 c16945c0, Context context, Bundle bundle) {
        super(true);
        this.f54874e = context;
        this.f54875f = bundle;
        this.f54876g = c16945c0;
    }

    @Override // com.google.android.gms.internal.measurement.C16945C0.a
    /* JADX INFO: renamed from: a */
    public final void mo20749a() {
        InterfaceC17188k0 interfaceC17188k0AsInterface;
        try {
            this.f54876g.getClass();
            C20856m.m27427h(this.f54874e);
            C16945C0 c16945c0 = this.f54876g;
            Context context = this.f54874e;
            c16945c0.getClass();
            try {
                interfaceC17188k0AsInterface = AbstractBinderC17209n0.asInterface(DynamiteModule.m20355c(context, DynamiteModule.f54280c, ModuleDescriptor.MODULE_ID).m20361b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.C16482a e10) {
                c16945c0.m20748c(e10, true, false);
                interfaceC17188k0AsInterface = null;
            }
            c16945c0.f54844h = interfaceC17188k0AsInterface;
            if (this.f54876g.f54844h == null) {
                String str = this.f54876g.f54837a;
                return;
            }
            int iM20354a = DynamiteModule.m20354a(this.f54874e, ModuleDescriptor.MODULE_ID);
            int iM20356d = DynamiteModule.m20356d(this.f54874e, ModuleDescriptor.MODULE_ID, false);
            C17279x0 c17279x0 = new C17279x0(118003L, Math.max(iM20354a, iM20356d), iM20356d < iM20354a, null, null, null, this.f54875f, C5174M0.m7516a(this.f54874e));
            InterfaceC17188k0 interfaceC17188k0 = this.f54876g.f54844h;
            C20856m.m27427h(interfaceC17188k0);
            interfaceC17188k0.initialize(new BinderC23744b(this.f54874e), c17279x0, this.f54845a);
        } catch (Exception e11) {
            this.f54876g.m20748c(e11, true, false);
        }
    }
}
