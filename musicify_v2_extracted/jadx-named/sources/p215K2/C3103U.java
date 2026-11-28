package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: K2.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.FileWriteScope", m24904f = "FileStorage.kt", m24905l = {C13449BR.inviter_email_id}, m24906m = "writeData")
public final class C3103U extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public FileOutputStream f10076a;

    /* JADX INFO: renamed from: b */
    public FileOutputStream f10077b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10078c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3104V<Object> f10079d;

    /* JADX INFO: renamed from: e */
    public int f10080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3103U(C3104V c3104v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10079d = c3104v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10078c = obj;
        this.f10080e |= Integer.MIN_VALUE;
        return this.f10079d.mo4907c(null, this);
    }
}
