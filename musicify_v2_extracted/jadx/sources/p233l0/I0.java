package p233l0;

import M.a;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Bundle;
import android.view.inputmethod.InputContentInfo;
import kotlin.jvm.internal.l;
import p508z2.c;
import p508z2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K0 f63053a;

    public I0(K0 k10) {
        this.f63053a = k10;
    }

    @Override // p508z2.c
    public final boolean a(d dVar, int i10, Bundle bundle) {
        int i11 = i10 & 1;
        K0 k10 = this.f63053a;
        if (i11 != 0) {
            try {
                dVar.f86432a.f86433a.requestPermission();
                InputContentInfo inputContentInfo = dVar.f86432a.f86433a;
                l.e(inputContentInfo, "null cannot be cast to non-null type android.os.Parcelable");
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e10) {
                e10.toString();
                k10.getClass();
                return false;
            }
        }
        C5284i.c cVar = k10.f63054a;
        ClipDescription description = dVar.f86432a.f86433a.getDescription();
        d.a aVar = dVar.f86432a;
        new ClipData(description, new ClipData.Item(aVar.f86433a.getContentUri()));
        aVar.f86433a.getDescription();
        aVar.f86433a.getLinkUri();
        if (bundle == null) {
            Bundle bundle2 = Bundle.EMPTY;
        }
        a aVar2 = cVar.f63266e;
        if (aVar2 == null) {
            return false;
        }
        aVar2.a();
        throw null;
    }
}
