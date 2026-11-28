package p033Bb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Bb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.browse.BrowsePageRequestKt", m24904f = "BrowsePageRequest.kt", m24905l = {C13449BR.isTitleEditable}, m24906m = "getAppUpdateCheck")
public final class C0341a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public SoftwareUpdatesResponse.Companion f1199a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f1200b;

    /* JADX INFO: renamed from: c */
    public int f1201c;

    public C0341a() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f1200b = obj;
        this.f1201c |= Integer.MIN_VALUE;
        return C0347g.m551a(this);
    }
}
