package p808p1;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.jvm.internal.C19981l;
import p683i1.C19058a;
import p683i1.C19059b;
import p683i1.InterfaceC19077t;

/* JADX INFO: renamed from: p1.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21380C {

    /* JADX INFO: renamed from: a */
    public static final C21380C f69462a = new C21380C();

    /* JADX INFO: renamed from: a */
    public final void m28143a(View view, InterfaceC19077t interfaceC19077t) {
        PointerIcon systemIcon;
        Context context = view.getContext();
        if (interfaceC19077t instanceof C19058a) {
            ((C19058a) interfaceC19077t).getClass();
            systemIcon = null;
        } else {
            systemIcon = interfaceC19077t instanceof C19059b ? PointerIcon.getSystemIcon(context, ((C19059b) interfaceC19077t).f61039b) : PointerIcon.getSystemIcon(context, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        }
        if (C19981l.m26521c(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
