package p389Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Sb.n5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {544, 548}, m24906m = "queryLibraryItem")
public final class C6107n5 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6072i5 f20602a;

    /* JADX INFO: renamed from: b */
    public MediaEntity f20603b;

    /* JADX INFO: renamed from: c */
    public BaseContentItem f20604c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f20605d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6072i5 f20606e;

    /* JADX INFO: renamed from: f */
    public int f20607f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6107n5(C6072i5 c6072i5, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f20606e = c6072i5;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f20605d = obj;
        this.f20607f |= Integer.MIN_VALUE;
        return C6072i5.m8411b(this.f20606e, null, this);
    }
}
