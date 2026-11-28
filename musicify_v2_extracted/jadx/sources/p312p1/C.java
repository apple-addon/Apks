package p312p1;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.jvm.internal.l;
import p173i1.C5044a;
import p173i1.C5045b;
import p173i1.InterfaceC5062t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f67778a = new C();

    public final void a(View view, InterfaceC5062t interfaceC5062t) {
        PointerIcon systemIcon;
        Context context = view.getContext();
        if (interfaceC5062t instanceof C5044a) {
            ((C5044a) interfaceC5062t).getClass();
            systemIcon = null;
        } else {
            systemIcon = interfaceC5062t instanceof C5045b ? PointerIcon.getSystemIcon(context, ((C5045b) interfaceC5062t).f59477b) : PointerIcon.getSystemIcon(context, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        if (l.c(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
