package p046C2;

import android.os.Bundle;
import android.view.View;
import android.widget.AutoCompleteTextView;
import androidx.credentials.playservices.HiddenActivity;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.playback.MediaSessionConstants;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p075D9.C0826c;
import p083Dh.InterfaceC0873e;
import p101Ed.InterfaceC1065g;
import p145Gf.C1689q;
import p149Gj.C1711b;
import p196J4.C2544B;
import p196J4.C2749n2;
import p196J4.C2754o1;
import p196J4.C2775r4;
import p437V.C6954z;
import p452Ve.InterfaceC7197g;
import p534Zg.C8339w;
import p534Zg.C8340x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p965y2.InterfaceC25275d;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: C2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0475a implements InterfaceC7197g, InterfaceC0873e, InterfaceC25275d, C0549w.a, InterfaceC1065g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1586b;

    public /* synthetic */ C0475a(Object obj, int i10) {
        this.f1585a = i10;
        this.f1586b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Object obj2 = this.f1586b;
        switch (this.f1585a) {
            case 1:
                SVMediaError mediaError = (SVMediaError) obj;
                C19981l.m26525g(mediaError, "mediaError");
                C0826c c0826c = (C0826c) obj2;
                if (mediaError.code() == SVMediaError.EnumC10513a.NoError) {
                    c0826c.mo1479c();
                } else {
                    c0826c.mo1477a();
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Bundle bundle = new Bundle();
                bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, zBooleanValue);
                ((C2544B) obj2).m4128q0(new C2775r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
                break;
        }
    }

    @Override // p101Ed.InterfaceC1065g
    public Object apply(Object obj) {
        C8339w c8339w = (C8339w) obj;
        ((C2749n2) this.f1586b).getClass();
        C8340x.f28982a.getClass();
        String strM1293b = C8340x.f28983b.m1293b(c8339w);
        C19981l.m26524f(strM1293b, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        c8339w.f28979a.name();
        byte[] bytes = strM1293b.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f1585a) {
            case 3:
                cVar.onMetadata((C25747z) this.f1586b);
                break;
            default:
                cVar.onMediaMetadataChanged(((C2754o1) this.f1586b).f8962p.f8969a.f8893B);
                break;
        }
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        Object obj2 = this.f1586b;
        switch (this.f1585a) {
            case 0:
                int i10 = HiddenActivity.f30998c;
                ((C0485k) obj2).invoke(obj);
                break;
            default:
                ((C6954z) obj2).invoke(obj);
                break;
        }
    }

    @Override // p965y2.InterfaceC25275d
    public void onTouchExplorationStateChanged(boolean z10) {
        C1689q c1689q = (C1689q) this.f1586b;
        AutoCompleteTextView autoCompleteTextView = c1689q.f5477h;
        if (autoCompleteTextView == null || C12960X0.m16705f(autoCompleteTextView)) {
            return;
        }
        int i10 = z10 ? 2 : 1;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c1689q.f5491d.setImportantForAccessibility(i10);
    }
}
