package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class OnDuplicatesDialogEvent extends C10512f {

    /* JADX INFO: renamed from: b */
    public final int f38400b;

    /* JADX INFO: renamed from: c */
    public final int f38401c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10506a f38402d;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10506a {
        /* JADX INFO: renamed from: a */
        void mo3650a(boolean z10);
    }

    public OnDuplicatesDialogEvent(int i10, int i11, InterfaceC10506a interfaceC10506a) {
        super(C10512f.a.DUPLICATES_DIALOG);
        this.f38400b = i10;
        this.f38401c = i11;
        this.f38402d = interfaceC10506a;
    }
}
