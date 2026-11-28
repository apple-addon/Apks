package p740l0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;
import kotlin.jvm.internal.C19981l;
import p252M.AbstractC3563a;
import p986z2.C25699d;
import p986z2.InterfaceC25698c;

/* JADX INFO: renamed from: l0.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20013I0 implements InterfaceC25698c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InputConnectionC20017K0 f64673a;

    public C20013I0(InputConnectionC20017K0 inputConnectionC20017K0) {
        this.f64673a = inputConnectionC20017K0;
    }

    @Override // p986z2.InterfaceC25698c
    /* JADX INFO: renamed from: a */
    public final boolean mo834a(C25699d c25699d, int i10, Bundle bundle) {
        int i11 = i10 & 1;
        InputConnectionC20017K0 inputConnectionC20017K0 = this.f64673a;
        if (i11 != 0) {
            try {
                c25699d.f88350a.f88351a.requestPermission();
                InputContentInfo inputContentInfo = c25699d.f88350a.f88351a;
                C19981l.m26523e(inputContentInfo, "null cannot be cast to non-null type android.os.Parcelable");
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e10) {
                e10.toString();
                inputConnectionC20017K0.getClass();
                return false;
            }
        }
        C20071i.c cVar = inputConnectionC20017K0.f64674a;
        ClipDescription description = c25699d.f88350a.f88351a.getDescription();
        C25699d.a aVar = c25699d.f88350a;
        new ClipData(description, new ClipData.Item(aVar.f88351a.getContentUri()));
        aVar.f88351a.getDescription();
        aVar.f88351a.getLinkUri();
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        AbstractC3563a abstractC3563a = cVar.f64888e;
        if (abstractC3563a == null) {
            return false;
        }
        abstractC3563a.m5478a();
        throw null;
    }
}
