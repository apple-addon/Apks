package com.apple.android.music.download.p585v3.artwork;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p167Hh.C1976i;
import p301O7.C4403d;
import p301O7.C4406g;
import p475Wh.C7482a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;", "Landroidx/work/Worker;", "LDh/e;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "Lzh/k;", "LO7/d;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtworkRepairWorker extends Worker implements InterfaceC0873e<MediaLibrary.MediaLibraryState>, InterfaceC25925k<C4403d> {

    /* JADX INFO: renamed from: a */
    public C1976i f44268a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0136b f44269b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkRepairWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(workerParams, "workerParams");
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b disposable) {
        C19981l.m26525g(disposable, "disposable");
        this.f44269b = disposable;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) {
        C1976i c1976i;
        MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
        C19981l.m26525g(mediaLibraryState2, "mediaLibraryState");
        if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.INITIALIZED) {
            if (mediaLibraryState2 != MediaLibrary.MediaLibraryState.ERROR || (c1976i = this.f44268a) == null) {
                return;
            }
            EnumC1101b.m1809a(c1976i);
            return;
        }
        C4406g.m6733c().m6737g();
        C4406g.m6733c().f14984e.mo32274d(this);
        C4406g.m6733c().m6735e();
        C1976i c1976i2 = this.f44268a;
        if (c1976i2 != null) {
            EnumC1101b.m1809a(c1976i2);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        C1976i c1976i = this.f44268a;
        if (c1976i != null) {
            EnumC1101b.m1809a(c1976i);
        }
        InterfaceC0136b interfaceC0136b = this.f44269b;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(C4403d c4403d) {
        C4403d event = c4403d;
        C19981l.m26525g(event, "event");
        int i10 = event.f14972a;
        if (i10 != 2) {
            if (i10 != 4) {
                return;
            }
            InterfaceC0136b interfaceC0136b = this.f44269b;
            if (interfaceC0136b != null) {
                interfaceC0136b.dispose();
            }
            this.f44269b = null;
            return;
        }
        if (event.f14973b > 0) {
            C4406g.m6733c().m6734d(event.f14974c);
            return;
        }
        InterfaceC0136b interfaceC0136b2 = this.f44269b;
        if (interfaceC0136b2 != null) {
            interfaceC0136b2.dispose();
        }
        this.f44269b = null;
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return new AbstractC9554c.a.C26114a();
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        MediaLibrary.MediaLibraryState mediaLibraryState = c10503a.f38372h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
            return new AbstractC9554c.a.C26114a();
        }
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            C4406g.m6733c().m6737g();
            C4406g.m6733c().f14984e.mo32274d(this);
            C4406g.m6733c().m6735e();
        } else {
            this.f44268a = c10503a.f38380p.m32280l(C7482a.f25399c).m32279j(this, C1434a.f4452e);
        }
        return new AbstractC9554c.a.c();
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        InterfaceC0136b interfaceC0136b = this.f44269b;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        this.f44269b = null;
    }
}
