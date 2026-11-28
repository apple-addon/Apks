package com.apple.android.music.common.views;

import android.os.Handler;
import androidx.databinding.ViewDataBinding;
import bi.C10075n;
import com.apple.android.music.commerce.fragments.RunnableC11329L;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.playback.C13449BR;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p881t8.C23301b;
import p881t8.C23304e;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12121a implements InterfaceC23302c {

    /* JADX INFO: renamed from: b */
    public static final Set<EnumC23303d> f43753b = C10075n.m14383q0(new EnumC23303d[]{EnumC23303d.SERVICE_CANCEL_ALL, EnumC23303d.SERVICE_COMPLETE_ALL, EnumC23303d.SERVICE_OUT_OF_STORAGE, EnumC23303d.SERVICE_PAUSED});

    /* JADX INFO: renamed from: a */
    public final WeakReference<SwipingAddDownloadStateButton> f43754a;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f43755a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.SERVICE_PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.SERVICE_OUT_OF_STORAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23303d.START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC23303d.IDLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC23303d.REQUEST_RECEIVED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC23303d.ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f43755a = iArr;
        }
    }

    public C12121a(WeakReference<SwipingAddDownloadStateButton> weakReference) {
        this.f43754a = weakReference;
    }

    /* JADX INFO: renamed from: a */
    public final void m16193a() {
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f43754a.get();
        if (swipingAddDownloadStateButton == null) {
            return;
        }
        MediaEntity item = swipingAddDownloadStateButton.getItem();
        swipingAddDownloadStateButton.m15867l(item, -1.0f);
        if (!(item instanceof Album)) {
            C12357a.f44236a.getClass();
            swipingAddDownloadStateButton.setNewState(C12357a.m16313i(item));
        } else {
            Handler handler = swipingAddDownloadStateButton.getHandler();
            if (handler != null) {
                handler.post(new RunnableC11329L(swipingAddDownloadStateButton, 1));
            }
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        MediaEntity item;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f43754a.get();
        return String.valueOf((swipingAddDownloadStateButton == null || (item = swipingAddDownloadStateButton.getItem()) == null) ? null : item.getPersistentId());
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f43754a.get();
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
            binding.mo11688j0(C13449BR.progress, Float.valueOf(f10));
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
        boolean zM26521c;
        C23304e c23304e;
        C23304e c23304e2;
        String string;
        C23304e c23304e3;
        Long persistentId;
        LibraryAttributes libraryAttributes;
        C19981l.m26525g(newState, "newState");
        WeakReference<SwipingAddDownloadStateButton> weakReference = this.f43754a;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = weakReference.get();
        if (swipingAddDownloadStateButton == null) {
            return;
        }
        MediaEntity item = swipingAddDownloadStateButton.getItem();
        if (item != null) {
            item.getPersistentId();
        }
        newState.toString();
        if (newState == EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
            return;
        }
        boolean z10 = true;
        if (c23301b != null) {
            c23301b.getId();
            if (item != null) {
                item.getPersistentId();
            }
            Objects.toString(newState);
            if (item == null || (persistentId = item.getPersistentId()) == null || persistentId.longValue() != c23301b.f77908c) {
                return;
            }
            if (newState == EnumC23303d.CANCEL) {
                m16193a();
                return;
            }
            Objects.toString(newState);
            SwipingAddDownloadStateButton swipingAddDownloadStateButton2 = weakReference.get();
            if (swipingAddDownloadStateButton2 == null) {
                return;
            }
            switch (a.f43755a[newState.ordinal()]) {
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
                    swipingAddDownloadStateButton2.mo15861f();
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
        if (item == null || !f43753b.contains(newState)) {
            return;
        }
        int i10 = a.f43755a[newState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                m16193a();
                return;
            } else {
                newState.toString();
                return;
            }
        }
        item.getTitle();
        item.getPersistentId();
        C12357a.m16310f();
        Long persistentId2 = item.getPersistentId();
        if (persistentId2 == null || (string = persistentId2.toString()) == null) {
            zM26521c = false;
        } else {
            WeakReference<C23304e> weakReference2 = swipingAddDownloadStateButton.f41856f;
            zM26521c = C19981l.m26521c((weakReference2 == null || (c23304e3 = weakReference2.get()) == null) ? null : Boolean.valueOf(c23304e3.m29609c(string)), Boolean.TRUE);
        }
        WeakReference<C23304e> weakReference3 = swipingAddDownloadStateButton.f41856f;
        if (weakReference3 != null && (c23304e2 = weakReference3.get()) != null) {
            EnumC23303d enumC23303d = c23304e2.f77911a.get(String.valueOf(item.getPersistentId()));
            if (enumC23303d != null && (enumC23303d == EnumC23303d.ERROR || enumC23303d == EnumC23303d.CANCEL)) {
                zM26521c = false;
            }
        }
        WeakReference<C23304e> weakReference4 = swipingAddDownloadStateButton.f41856f;
        boolean z11 = (weakReference4 == null || (c23304e = weakReference4.get()) == null || !c23304e.m29608b(String.valueOf(item.getPersistentId()))) ? false : true;
        item.getTitle();
        item.getPersistentId();
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        if (libraryAttributes2 != null) {
            libraryAttributes2.getInMyLibrary();
        }
        int i11 = SwipingAddDownloadStateButton.f41849L;
        if (zM26521c) {
            LibraryAttributes libraryAttributes3 = item.getLibraryAttributes();
            if (libraryAttributes3 == null || !libraryAttributes3.getInMyLibrary()) {
                swipingAddDownloadStateButton.setNewState(0);
            } else {
                swipingAddDownloadStateButton.setNewState(3);
            }
        } else if (z11) {
            swipingAddDownloadStateButton.setNewState(2);
            float fM16311g = C12357a.m16311g(String.valueOf(item.getPersistentId()));
            z10 = fM16311g <= 0.0f;
            swipingAddDownloadStateButton.m15867l(item, fM16311g);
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

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        Long persistentId;
        SwipingAddDownloadStateButton swipingAddDownloadStateButton = this.f43754a.get();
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
