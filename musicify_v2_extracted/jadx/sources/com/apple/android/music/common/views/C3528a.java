package com.apple.android.music.common.views;

import android.os.Handler;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.playback.BR;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3528a implements p398t8.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<p398t8.d> f42548b = p042bi.n.q0(new p398t8.d[]{p398t8.d.SERVICE_CANCEL_ALL, p398t8.d.SERVICE_COMPLETE_ALL, p398t8.d.SERVICE_OUT_OF_STORAGE, p398t8.d.SERVICE_PAUSED});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<SwipingAddDownloadStateButton> f42549a;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0510a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42550a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.SERVICE_PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p398t8.d.SERVICE_OUT_OF_STORAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p398t8.d.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p398t8.d.COMPLETE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p398t8.d.START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p398t8.d.IDLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p398t8.d.REQUEST_RECEIVED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p398t8.d.ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f42550a = iArr;
        }
    }

    public C3528a(WeakReference<SwipingAddDownloadStateButton> weakReference) {
        this.f42549a = weakReference;
    }

    public final void a() {
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f42549a.get();
        if (swipingAddDownloadStateButton == null) {
            return;
        }
        MediaEntity item = swipingAddDownloadStateButton.getItem();
        swipingAddDownloadStateButton.l(item, -1.0f);
        if (!(item instanceof Album)) {
            com.apple.android.music.download.controller.a.f43025a.getClass();
            swipingAddDownloadStateButton.setNewState(com.apple.android.music.download.controller.a.i(item));
        } else {
            Handler handler = swipingAddDownloadStateButton.getHandler();
            if (handler != null) {
                handler.post(new com.apple.android.music.commerce.fragments.L(swipingAddDownloadStateButton, 1));
            }
        }
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        MediaEntity item;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f42549a.get();
        return String.valueOf((swipingAddDownloadStateButton == null || (item = swipingAddDownloadStateButton.getItem()) == null) ? null : item.getPersistentId());
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f42549a.get();
        MediaEntity item = swipingAddDownloadStateButton != null ? swipingAddDownloadStateButton.getItem() : null;
        if (item == null) {
            return;
        }
        item.getTitle();
        item.getPersistentId();
        Objects.toString(Thread.currentThread());
        Attributes attributes = item.getAttributes();
        if (attributes != null) {
            attributes.setDownloadProgress(Float.valueOf(f10));
        }
        ViewDataBinding binding = swipingAddDownloadStateButton.getBinding();
        if (binding != null) {
            binding.j0(BR.progress, Float.valueOf(f10));
        }
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
        boolean zC;
        p398t8.e eVar;
        p398t8.e eVar2;
        String string;
        p398t8.e eVar3;
        Long persistentId;
        LibraryAttributes libraryAttributes;
        kotlin.jvm.internal.l.g(newState, "newState");
        WeakReference<SwipingAddDownloadStateButton> weakReference = this.f42549a;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = weakReference.get();
        if (swipingAddDownloadStateButton == null) {
            return;
        }
        MediaEntity item = swipingAddDownloadStateButton.getItem();
        if (item != null) {
            item.getPersistentId();
        }
        newState.toString();
        if (newState == p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
            return;
        }
        boolean z10 = true;
        if (bVar != null) {
            bVar.getId();
            if (item != null) {
                item.getPersistentId();
            }
            Objects.toString(newState);
            if (item == null || (persistentId = item.getPersistentId()) == null || persistentId.longValue() != bVar.f76163c) {
                return;
            }
            if (newState == p398t8.d.CANCEL) {
                a();
                return;
            }
            Objects.toString(newState);
            SwipingAddDownloadStateButton swipingAddDownloadStateButton2 = weakReference.get();
            if (swipingAddDownloadStateButton2 == null) {
                return;
            }
            switch (C0510a.f42550a[newState.ordinal()]) {
                case 5:
                    swipingAddDownloadStateButton2.setNewState(1);
                    break;
                case 6:
                    MediaEntity item2 = swipingAddDownloadStateButton2.getItem();
                    if (item2 != null && (libraryAttributes = item2.getLibraryAttributes()) != null) {
                        libraryAttributes.setDownloaded(true);
                    }
                    swipingAddDownloadStateButton2.setNewState(3);
                    break;
                case 7:
                case 8:
                    swipingAddDownloadStateButton2.setNewState(2);
                    break;
                case 9:
                    swipingAddDownloadStateButton2.f();
                    break;
                case 10:
                    swipingAddDownloadStateButton2.setNewState(1);
                    break;
                default:
                    newState.toString();
                    break;
            }
            return;
        }
        if (item == null || !f42548b.contains(newState)) {
            return;
        }
        int i10 = C0510a.f42550a[newState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                a();
                return;
            } else {
                newState.toString();
                return;
            }
        }
        item.getTitle();
        item.getPersistentId();
        com.apple.android.music.download.controller.a.f();
        Long persistentId2 = item.getPersistentId();
        if (persistentId2 == null || (string = persistentId2.toString()) == null) {
            zC = false;
        } else {
            WeakReference<p398t8.e> weakReference2 = swipingAddDownloadStateButton.f40669f;
            zC = kotlin.jvm.internal.l.c((weakReference2 == null || (eVar3 = weakReference2.get()) == null) ? null : Boolean.valueOf(eVar3.c(string)), Boolean.TRUE);
        }
        WeakReference<p398t8.e> weakReference3 = swipingAddDownloadStateButton.f40669f;
        if (weakReference3 != null && (eVar2 = weakReference3.get()) != null) {
            p398t8.d dVar = eVar2.f76166a.get(String.valueOf(item.getPersistentId()));
            if (dVar != null && (dVar == p398t8.d.ERROR || dVar == p398t8.d.CANCEL)) {
                zC = false;
            }
        }
        WeakReference<p398t8.e> weakReference4 = swipingAddDownloadStateButton.f40669f;
        boolean z11 = (weakReference4 == null || (eVar = weakReference4.get()) == null || !eVar.b(String.valueOf(item.getPersistentId()))) ? false : true;
        item.getTitle();
        item.getPersistentId();
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        if (libraryAttributes2 != null) {
            libraryAttributes2.getInMyLibrary();
        }
        int i11 = SwipingAddDownloadStateButton.f40662L;
        if (zC) {
            LibraryAttributes libraryAttributes3 = item.getLibraryAttributes();
            if (libraryAttributes3 == null || !libraryAttributes3.getInMyLibrary()) {
                swipingAddDownloadStateButton.setNewState(0);
            } else {
                swipingAddDownloadStateButton.setNewState(3);
            }
        } else if (z11) {
            swipingAddDownloadStateButton.setNewState(2);
            float fG = com.apple.android.music.download.controller.a.g(String.valueOf(item.getPersistentId()));
            z10 = fG <= 0.0f;
            swipingAddDownloadStateButton.l(item, fG);
        } else {
            LibraryAttributes libraryAttributes4 = item.getLibraryAttributes();
            if (libraryAttributes4 == null || !libraryAttributes4.getInMyLibrary()) {
                swipingAddDownloadStateButton.setNewState(0);
            } else {
                swipingAddDownloadStateButton.setNewState(1);
            }
        }
        if (z10) {
            swipingAddDownloadStateButton.setNewState(4);
        }
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        Long persistentId;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f42549a.get();
        MediaEntity item = swipingAddDownloadStateButton != null ? swipingAddDownloadStateButton.getItem() : null;
        boolean z10 = ((item == null || (persistentId = item.getPersistentId()) == null) ? 0L : persistentId.longValue()) > 0;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getPersistentId();
        }
        return z10;
    }
}
