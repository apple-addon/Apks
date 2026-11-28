package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import com.apple.android.music.mediaapi.models.mli.MliProgress;
import com.apple.android.music.mli.MLIViewModel;
import java.util.Iterator;
import p279N5.C3870Z;

/* JADX INFO: renamed from: androidx.work.impl.utils.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9557a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34611a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34612b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34613c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34614d;

    public /* synthetic */ RunnableC9557a(Object obj, Object obj2, Object obj3, int i10) {
        this.f34611a = i10;
        this.f34612b = obj;
        this.f34613c = obj2;
        this.f34614d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34611a) {
            case 0:
                Iterator<String> it = ((WorkDatabase) this.f34612b).mo13940g().mo8970g((String) this.f34613c).iterator();
                while (it.hasNext()) {
                    C9559c.m13948a((C3870Z) this.f34614d, it.next());
                }
                break;
            default:
                ((MLIViewModel) this.f34612b).showCompletionBanner((MliProgress.MliProgressResult) this.f34613c, (MLIViewModel.InterfaceC13342a) this.f34614d);
                break;
        }
    }
}
