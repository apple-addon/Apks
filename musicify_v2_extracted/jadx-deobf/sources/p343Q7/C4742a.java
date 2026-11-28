package p343Q7;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21240s;

/* JADX INFO: renamed from: Q7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4742a implements InterfaceC21240s {
    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String title = (String) obj;
        C19981l.m26525g(title, "title");
        C4746e.a aVar = C4746e.a.MLI_INITIATE_IMPORT;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return new C4746e(aVar, title, (String) obj2, AppleMusicApplication.C10541a.m15193a().getString(R.string.mli_entry_action_text), null, (InterfaceC21222a) obj3, (InterfaceC21222a) obj4, null, (String) obj5, null, 1312);
    }
}
