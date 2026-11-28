package p369Rc;

import android.graphics.drawable.BitmapDrawable;
import com.google.android.gms.internal.measurement.C17204m2;
import com.google.android.gms.internal.measurement.InterfaceC17007L;
import com.google.android.gms.internal.measurement.InterfaceC17229q;
import java.io.File;
import p183Ic.C2364i;
import p183Ic.EnumC2358c;
import p183Ic.InterfaceC2367l;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5087b implements InterfaceC2367l, InterfaceC17007L {

    /* JADX INFO: renamed from: a */
    public final Object f17319a;

    /* JADX INFO: renamed from: b */
    public final Object f17320b;

    public /* synthetic */ C5087b(Object obj, Object obj2) {
        this.f17319a = obj;
        this.f17320b = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17007L
    /* JADX INFO: renamed from: a */
    public C17204m2 mo1802a(InterfaceC17229q interfaceC17229q) {
        String str = (String) this.f17320b;
        C17204m2 c17204m2 = (C17204m2) this.f17319a;
        c17204m2.m21603e(str, interfaceC17229q);
        return c17204m2;
    }

    @Override // p183Ic.InterfaceC2367l
    /* JADX INFO: renamed from: b */
    public EnumC2358c mo2929b(C2364i c2364i) {
        return EnumC2358c.TRANSFORMED;
    }

    @Override // p183Ic.InterfaceC2359d
    /* JADX INFO: renamed from: c */
    public boolean mo1546c(Object obj, File file, C2364i c2364i) {
        return ((C5088c) this.f17320b).mo1546c(new C5090e((InterfaceC3493b) this.f17319a, ((BitmapDrawable) ((InterfaceC3281v) obj).get()).getBitmap()), file, c2364i);
    }

    public C5087b(Object obj) {
        this.f17319a = obj;
        this.f17320b = Thread.currentThread();
    }
}
