package C2;

import C3.C1004w;
import Gf.q;
import Gj.C1150b;
import J4.B;
import J4.C1437n2;
import J4.C1441o1;
import J4.r4;
import V.C2534z;
import Zg.w;
import Zg.x;
import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.credentials.playservices.HiddenActivity;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library3.X0;
import com.apple.android.music.playback.MediaSessionConstants;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p509z3.F;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Ve.g, Dh.e, p488y2.d, C1004w.a, Ed.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1593b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1592a = i10;
        this.f1593b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Object obj2 = this.f1593b;
        switch (this.f1592a) {
            case 1:
                SVMediaError mediaError = (SVMediaError) obj;
                kotlin.jvm.internal.l.g(mediaError, "mediaError");
                D9.c cVar = (D9.c) obj2;
                if (mediaError.code() == SVMediaError.a.NoError) {
                    cVar.c();
                } else {
                    cVar.a();
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Bundle bundle = new Bundle();
                bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, zBooleanValue);
                ((B) obj2).q0(new r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
                break;
        }
    }

    @Override // Ed.g
    public Object apply(Object obj) {
        w wVar = (w) obj;
        ((C1437n2) this.f1593b).getClass();
        x.f28575a.getClass();
        String strB = x.f28576b.b(wVar);
        kotlin.jvm.internal.l.f(strB, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        wVar.f28572a.name();
        byte[] bytes = strB.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f1592a) {
            case 3:
                cVar.onMetadata((z) this.f1593b);
                break;
            default:
                cVar.onMediaMetadataChanged(((C1441o1) this.f1593b).f8856p.f8863a.f8791B);
                break;
        }
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        Object obj2 = this.f1593b;
        switch (this.f1592a) {
            case 0:
                int i10 = HiddenActivity.f30545c;
                ((k) obj2).invoke(obj);
                break;
            default:
                ((C2534z) obj2).invoke(obj);
                break;
        }
    }

    @Override // p488y2.d
    public void onTouchExplorationStateChanged(boolean z10) {
        q qVar = (q) this.f1593b;
        AutoCompleteTextView autoCompleteTextView = qVar.f5435h;
        if (autoCompleteTextView == null || X0.f(autoCompleteTextView)) {
            return;
        }
        int i10 = z10 ? 2 : 1;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        qVar.f5448d.setImportantForAccessibility(i10);
    }
}
