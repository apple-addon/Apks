package Q7;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import p308oi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements s {
    @Override // p308oi.s
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String title = (String) obj;
        kotlin.jvm.internal.l.g(title, "title");
        e.a aVar = e.a.MLI_INITIATE_IMPORT;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return new e(aVar, title, (String) obj2, AppleMusicApplication.a.a().getString(R.string.mli_entry_action_text), null, (p308oi.a) obj3, (p308oi.a) obj4, null, (String) obj5, null, 1312);
    }
}
