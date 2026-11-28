package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 extends C0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f53433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f53434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0 f53435g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(C0 c10, Context context, Bundle bundle) {
        super(true);
        this.f53433e = context;
        this.f53434f = bundle;
        this.f53435g = c10;
    }

    @Override // com.google.android.gms.internal.measurement.C0.a
    public final void a() {
        InterfaceC4630k0 interfaceC4630k0AsInterface;
        try {
            this.f53435g.getClass();
            C5538m.h(this.f53433e);
            C0 c10 = this.f53435g;
            Context context = this.f53433e;
            c10.getClass();
            try {
                interfaceC4630k0AsInterface = AbstractBinderC4651n0.asInterface(DynamiteModule.c(context, DynamiteModule.f52845c, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.a e10) {
                c10.c(e10, true, false);
                interfaceC4630k0AsInterface = null;
            }
            c10.f53403h = interfaceC4630k0AsInterface;
            if (this.f53435g.f53403h == null) {
                String str = this.f53435g.f53396a;
                return;
            }
            int iA = DynamiteModule.a(this.f53433e, ModuleDescriptor.MODULE_ID);
            int iD = DynamiteModule.d(this.f53433e, ModuleDescriptor.MODULE_ID, false);
            C4720x0 c4720x0 = new C4720x0(118003L, Math.max(iA, iD), iD < iA, null, null, null, this.f53434f, Re.M0.a(this.f53433e));
            InterfaceC4630k0 interfaceC4630k0 = this.f53435g.f53403h;
            C5538m.h(interfaceC4630k0);
            interfaceC4630k0.initialize(new p441ve.b(this.f53433e), c4720x0, this.f53404a);
        } catch (Exception e11) {
            this.f53435g.c(e11, true, false);
        }
    }
}
