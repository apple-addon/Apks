package p389Sb;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.utils.EnumC15481A0;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p661h.AbstractC18834c;
import p661h.C18842k;
import p661h.C18843l;
import p784o.C20925d;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6138s1 implements InterfaceC6096m1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentCallbacksC9028o f20709a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<AbstractC18834c<C18842k>> f20710b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f20711c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f20712d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19964F<AbstractC18834c<Uri>> f20713e;

    public C6138s1(ComponentCallbacksC9028o componentCallbacksC9028o, C19964F<AbstractC18834c<C18842k>> c19964f, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, C19964F<AbstractC18834c<Uri>> c19964f2) {
        this.f20709a = componentCallbacksC9028o;
        this.f20710b = c19964f;
        this.f20711c = interfaceC21222a;
        this.f20712d = interfaceC21222a2;
        this.f20713e = c19964f2;
    }

    @Override // p389Sb.InterfaceC6096m1
    /* JADX INFO: renamed from: b */
    public final void mo8432b(String str, Integer num) {
        int iIntValue;
        PackageManager packageManager;
        final ComponentCallbacksC9028o componentCallbacksC9028o = this.f20709a;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Context context = componentCallbacksC9028o.getContext();
            iIntValue = (context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("android.hardware.camera.any")) ? R.array.select_image_dialog_items_no_camera : R.array.select_image_dialog_items;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(new C20925d(componentCallbacksC9028o.getContext(), R.style.AlertDialogCustom));
        builder.setCancelable(true);
        builder.setTitle(str);
        final String[] stringArray = componentCallbacksC9028o.requireContext().getResources().getStringArray(iIntValue);
        C19981l.m26524f(stringArray, "getStringArray(...)");
        final C19964F<AbstractC18834c<C18842k>> c19964f = this.f20710b;
        final InterfaceC21222a<Unit> interfaceC21222a = this.f20711c;
        final InterfaceC21222a<Unit> interfaceC21222a2 = this.f20712d;
        final C19964F<AbstractC18834c<Uri>> c19964f2 = this.f20713e;
        builder.setItems(stringArray, new DialogInterface.OnClickListener() { // from class: Sb.n1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                EnumC15481A0 enumC15481A0;
                EnumC15481A0.a aVar = EnumC15481A0.Companion;
                String str2 = stringArray[i10];
                C19981l.m26524f(str2, "get(...)");
                aVar.getClass();
                EnumC15481A0[] enumC15481A0ArrValues = EnumC15481A0.values();
                int length = enumC15481A0ArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        enumC15481A0 = null;
                        break;
                    }
                    enumC15481A0 = enumC15481A0ArrValues[i11];
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    if (C19981l.m26521c(AppleMusicApplication.C10541a.m15193a().getString(enumC15481A0.m19269a()), str2)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                int i12 = enumC15481A0 == null ? -1 : C6124q1.a.f20663a[enumC15481A0.ordinal()];
                if (i12 == 1) {
                    C6124q1.m8438b(componentCallbacksC9028o, c19964f2);
                    return;
                }
                if (i12 == 2) {
                    AbstractC18834c abstractC18834c = (AbstractC18834c) c19964f.f64587a;
                    if (abstractC18834c != null) {
                        abstractC18834c.mo12333a(C18843l.m25087a(), null);
                        return;
                    }
                    return;
                }
                if (i12 == 3) {
                    interfaceC21222a.invoke();
                } else {
                    if (i12 != 4) {
                        return;
                    }
                    interfaceC21222a2.invoke();
                }
            }
        });
        builder.create().show();
    }
}
