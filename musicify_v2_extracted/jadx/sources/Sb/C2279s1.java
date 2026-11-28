package Sb;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2279s1 implements InterfaceC2238m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f20447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<p152h.k>> f20448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f20449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f20450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<Uri>> f20451e;

    public C2279s1(ComponentCallbacksC2867o componentCallbacksC2867o, kotlin.jvm.internal.F<p152h.c<p152h.k>> f10, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, kotlin.jvm.internal.F<p152h.c<Uri>> f11) {
        this.f20447a = componentCallbacksC2867o;
        this.f20448b = f10;
        this.f20449c = aVar;
        this.f20450d = aVar2;
        this.f20451e = f11;
    }

    @Override // Sb.InterfaceC2238m1
    public final void b(String str, Integer num) {
        int iIntValue;
        PackageManager packageManager;
        final ComponentCallbacksC2867o componentCallbacksC2867o = this.f20447a;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Context context = componentCallbacksC2867o.getContext();
            iIntValue = (context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("android.hardware.camera.any")) ? R.array.select_image_dialog_items_no_camera : R.array.select_image_dialog_items;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(new p289o.d(componentCallbacksC2867o.getContext(), R.style.AlertDialogCustom));
        builder.setCancelable(true);
        builder.setTitle(str);
        final String[] stringArray = componentCallbacksC2867o.requireContext().getResources().getStringArray(iIntValue);
        kotlin.jvm.internal.l.f(stringArray, "getStringArray(...)");
        final kotlin.jvm.internal.F<p152h.c<p152h.k>> f10 = this.f20448b;
        final p308oi.a<Unit> aVar = this.f20449c;
        final p308oi.a<Unit> aVar2 = this.f20450d;
        final kotlin.jvm.internal.F<p152h.c<Uri>> f11 = this.f20451e;
        builder.setItems(stringArray, new DialogInterface.OnClickListener() { // from class: Sb.n1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                com.apple.android.music.utils.A0 a10;
                com.apple.android.music.utils.A0.a aVar3 = com.apple.android.music.utils.A0.Companion;
                String str2 = stringArray[i10];
                kotlin.jvm.internal.l.f(str2, "get(...)");
                aVar3.getClass();
                com.apple.android.music.utils.A0[] a0ArrValues = com.apple.android.music.utils.A0.values();
                int length = a0ArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        a10 = null;
                        break;
                    }
                    a10 = a0ArrValues[i11];
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    if (kotlin.jvm.internal.l.c(AppleMusicApplication.a.a().getString(a10.a()), str2)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                int i12 = a10 == null ? -1 : C2266q1.a.f20401a[a10.ordinal()];
                if (i12 == 1) {
                    C2266q1.b(componentCallbacksC2867o, f11);
                    return;
                }
                if (i12 == 2) {
                    p152h.c cVar = (p152h.c) f10.f62969a;
                    if (cVar != null) {
                        cVar.a(p152h.l.a(), null);
                        return;
                    }
                    return;
                }
                if (i12 == 3) {
                    aVar.invoke();
                } else {
                    if (i12 != 4) {
                        return;
                    }
                    aVar2.invoke();
                }
            }
        });
        builder.create().show();
    }
}
