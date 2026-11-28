package com.apple.android.music.utils;

import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p105Eh.EnumC1101b;
import p167Hh.C1976i;

/* JADX INFO: renamed from: com.apple.android.music.utils.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15587t<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15585s f52814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15585s.a f52815b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f52816c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f52817d;

    public C15587t(C15585s c15585s, C15585s.a aVar, long j10, boolean z10) {
        this.f52814a = c15585s;
        this.f52815b = aVar;
        this.f52816c = j10;
        this.f52817d = z10;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        C1976i c1976i;
        MediaLibrary.MediaLibraryState it = (MediaLibrary.MediaLibraryState) obj;
        C19981l.m26525g(it, "it");
        MediaLibrary.MediaLibraryState mediaLibraryState = MediaLibrary.MediaLibraryState.INITIALIZED;
        C15585s c15585s = this.f52814a;
        if (it != mediaLibraryState) {
            if (it != MediaLibrary.MediaLibraryState.ERROR || (c1976i = c15585s.f52792a) == null) {
                return;
            }
            EnumC1101b.m1809a(c1976i);
            return;
        }
        C15585s.b bVar = C15585s.f52788c;
        c15585s.m19474e(this.f52815b, this.f52816c, this.f52817d);
        C1976i c1976i2 = c15585s.f52792a;
        if (c1976i2 != null) {
            EnumC1101b.m1809a(c1976i2);
        }
    }
}
