package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.dynamite.DynamiteModule;
import ge.C18732b;
import p582ce.C10313f;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16539G {

    /* JADX INFO: renamed from: a */
    public static final C18732b f54343a = new C18732b("CastDynamiteModule", null);

    /* JADX INFO: renamed from: a */
    public static InterfaceC16579L m20387a(Context context) throws C10313f {
        try {
            IBinder iBinderM20361b = DynamiteModule.m20355c(context, DynamiteModule.f54279b, "com.google.android.gms.cast.framework.dynamite").m20361b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (iBinderM20361b == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM20361b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return iInterfaceQueryLocalInterface instanceof InterfaceC16579L ? (InterfaceC16579L) iInterfaceQueryLocalInterface : new C16571K(iBinderM20361b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
        } catch (DynamiteModule.C16482a e10) {
            throw new C10313f(e10);
        }
    }
}
