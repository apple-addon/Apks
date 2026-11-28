package com.apple.android.music.common;

import J4.C1420k0;
import Nj.C1699g;
import Uj.C2505d;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Unit;
import p338q8.InterfaceC6171w0;

/* JADX INFO: renamed from: com.apple.android.music.common.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3407a extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f40723k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseContentItem f40724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewDataBinding f40725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f40727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC6171w0 f40728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference<p398t8.e> f40730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ah.a f40731h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.J0 f40732j;

    /* JADX INFO: renamed from: com.apple.android.music.common.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0493a implements p308oi.l<P9.d, Unit> {
        public C0493a() {
        }

        @Override // p308oi.l
        public final Unit invoke(P9.d dVar) {
            Object obj = dVar.f15331b;
            boolean z10 = obj instanceof AddToLibrarySuccessMLEvent;
            AbstractC3407a abstractC3407a = AbstractC3407a.this;
            if (z10) {
                int i10 = AbstractC3407a.f40723k;
                if (abstractC3407a.g((AddToLibrarySuccessMLEvent) obj)) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.f40724a.setInLibrary(true);
                    F9.o.x(abstractC3407a.f40724a).i(p502yh.a.a()).j(new C1420k0(abstractC3407a, 1), Fh.a.f4432e);
                }
            } else if (obj instanceof AddToLibraryFailedMLEvent) {
                int i11 = AbstractC3407a.f40723k;
                if (abstractC3407a.g((AddToLibraryFailedMLEvent) obj)) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.setState(0);
                }
            } else if (obj instanceof RemoveOfflineAvailableSuccessMLEvent) {
                RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent = (RemoveOfflineAvailableSuccessMLEvent) obj;
                int i12 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(removeOfflineAvailableSuccessMLEvent) || abstractC3407a.f(removeOfflineAvailableSuccessMLEvent)) {
                    abstractC3407a.f40724a.setDownloaded(false);
                    abstractC3407a.f40724a.setDownloading(false);
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.setState(1);
                }
            } else if (obj instanceof RemoveFromLibraryFailedMLEvent) {
                RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent = (RemoveFromLibraryFailedMLEvent) obj;
                int i13 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(removeFromLibraryFailedMLEvent) || abstractC3407a.f(removeFromLibraryFailedMLEvent)) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.setState(1);
                }
            } else if (obj instanceof RemoveFromLibrarySuccessMLEvent) {
                RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = (RemoveFromLibrarySuccessMLEvent) obj;
                int i14 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(removeFromLibrarySuccessMLEvent) || abstractC3407a.f(removeFromLibrarySuccessMLEvent)) {
                    abstractC3407a.f40724a.setInLibrary(false);
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.f40724a.setPersistentId(0L);
                    abstractC3407a.setState(0);
                }
            } else if (obj instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent = (RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) obj;
                int i15 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(removeFromLibraryStartMLEvent) || abstractC3407a.f(removeFromLibraryStartMLEvent)) {
                    abstractC3407a.setState(6);
                }
            } else if (obj instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                int i16 = AbstractC3407a.f40723k;
                if (abstractC3407a.g((AddToLibraryMLAction.AddToLibraryStartMLEvent) obj)) {
                    abstractC3407a.setState(6);
                }
            } else if (obj instanceof RemoveOfflineAvailableMLAction.a) {
                RemoveOfflineAvailableMLAction.a aVar = (RemoveOfflineAvailableMLAction.a) obj;
                int i17 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(aVar) || abstractC3407a.f(aVar)) {
                    abstractC3407a.setState(4);
                }
            } else if (obj instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent = (RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) obj;
                int i18 = AbstractC3407a.f40723k;
                if (abstractC3407a.g(removeOfflineAvailableFailedMLEvent) || abstractC3407a.f(removeOfflineAvailableFailedMLEvent)) {
                    abstractC3407a.setState(3);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements p522zh.k<MediaLibrary.MediaLibraryState> {
        public b() {
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            AbstractC3407a.this.f40731h.c(bVar);
        }

        @Override // p522zh.k
        public final void b() {
            int i10 = AbstractC3407a.f40723k;
        }

        @Override // p522zh.k
        public final void c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
                AbstractC3407a.this.setEnableButton(true);
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            int i10 = AbstractC3407a.f40723k;
            th2.toString();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements p398t8.c {
        public c() {
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return Long.valueOf(AbstractC3407a.this.f40724a.getPersistentId()).toString();
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            AbstractC3407a abstractC3407a = AbstractC3407a.this;
            BaseContentItem baseContentItem = abstractC3407a.f40724a;
            if (baseContentItem != null) {
                baseContentItem.setProgress(f10);
                abstractC3407a.f40725b.j0(BR.progress, Float.valueOf(f10));
                abstractC3407a.f40725b.n();
            }
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
            if (dVar == p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
                return;
            }
            AbstractC3407a abstractC3407a = AbstractC3407a.this;
            if (bVar == null) {
                BaseContentItem baseContentItem = abstractC3407a.f40724a;
                if (baseContentItem != null && bVar == null && (dVar == p398t8.d.SERVICE_CANCEL_ALL || dVar == p398t8.d.SERVICE_COMPLETE_ALL || dVar == p398t8.d.SERVICE_OUT_OF_STORAGE)) {
                    baseContentItem.setLoading(false);
                    abstractC3407a.f40724a.setDownloading(false);
                    abstractC3407a.h(abstractC3407a.f40724a);
                    abstractC3407a.b(abstractC3407a.f40724a);
                    return;
                }
                if (baseContentItem == null || dVar != p398t8.d.SERVICE_PAUSED) {
                    return;
                }
                int i10 = AbstractC3407a.f40723k;
                baseContentItem.getTitle();
                abstractC3407a.f40724a.getPersistentId();
                abstractC3407a.b(abstractC3407a.f40724a);
                return;
            }
            int i11 = AbstractC3407a.f40723k;
            bVar.getId();
            abstractC3407a.f40724a.getPersistentId();
            Objects.toString(dVar);
            if (abstractC3407a.f40724a.getPersistentId() == bVar.f76163c) {
                p398t8.d dVar2 = p398t8.d.CANCEL;
                if (dVar == dVar2) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.f40724a.setDownloading(false);
                    abstractC3407a.h(abstractC3407a.f40724a);
                    abstractC3407a.b(abstractC3407a.f40724a);
                    return;
                }
                if (dVar == dVar2) {
                    abstractC3407a.setState(1);
                    return;
                }
                if (dVar == p398t8.d.COMPLETE) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.f40724a.setDownloaded(true);
                    abstractC3407a.f40724a.setDownloading(false);
                    abstractC3407a.b(abstractC3407a.f40724a);
                    return;
                }
                if (dVar == p398t8.d.START || dVar == p398t8.d.IDLE) {
                    abstractC3407a.setState(2);
                    return;
                }
                if (dVar == p398t8.d.REQUEST_RECEIVED) {
                    abstractC3407a.d();
                } else if (dVar == p398t8.d.ERROR) {
                    abstractC3407a.f40724a.setLoading(false);
                    abstractC3407a.f40724a.setDownloading(false);
                    abstractC3407a.b(abstractC3407a.f40724a);
                }
            }
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
            BaseContentItem baseContentItem = AbstractC3407a.this.f40724a;
            return baseContentItem != null && baseContentItem.getPersistentId() > 0;
        }
    }

    public AbstractC3407a(Context context) {
        this(context, null, 0);
    }

    public static void a(AbstractC3407a abstractC3407a, CollectionItemView collectionItemView, InterfaceC6171w0 interfaceC6171w0, R0 r10, boolean z10, boolean z11, boolean z12, int i10, boolean z13, boolean z14, boolean z15) {
        abstractC3407a.setBindingComponent(interfaceC6171w0);
        abstractC3407a.setCollectionItemView(collectionItemView);
        abstractC3407a.setController(r10);
        abstractC3407a.setIsEditMode(z10);
        abstractC3407a.setAddMusicToPlaylistMode(z11);
        abstractC3407a.setIsItemSelected(z12);
        abstractC3407a.setPosition(i10);
        abstractC3407a.setIsShowOffYourPlaylistMode(z13);
        abstractC3407a.setSwipingActionSupported(z14);
        abstractC3407a.setAvailable(z15);
    }

    private p522zh.k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new b();
    }

    private void setActionEnabled(int i10) {
        this.f40725b.j0(BR.isActionDisabled, Boolean.valueOf(i10 == 6));
    }

    private void setAddMusicToPlaylistMode(boolean z10) {
        this.f40725b.j0(13, Boolean.valueOf(z10));
    }

    private void setBindingComponent(InterfaceC6171w0 interfaceC6171w0) {
        if (interfaceC6171w0 == null || this.f40728e != null) {
            return;
        }
        this.f40728e = interfaceC6171w0;
        this.f40725b = androidx.databinding.g.d(LayoutInflater.from(getContext()), getBindingLayoutId(), this, true, interfaceC6171w0);
    }

    private void setCollectionItemView(CollectionItemView collectionItemView) {
        if (this.f40725b == null) {
            this.f40725b = androidx.databinding.g.d(LayoutInflater.from(getContext()), getBindingLayoutId(), this, true, androidx.databinding.g.f30585b);
        }
        if (collectionItemView instanceof ItemWrapper) {
            ItemWrapper itemWrapper = (ItemWrapper) collectionItemView;
            if (itemWrapper.getSourceItem() instanceof BaseContentItem) {
                this.f40724a = (BaseContentItem) itemWrapper.getSourceItem();
            } else {
                CollectionItemView sourceItem = itemWrapper.getSourceItem();
                if (sourceItem instanceof PageModule) {
                    PageModule pageModule = (PageModule) sourceItem;
                    R6.b.m(CarrierLinkQueryParameters.ADAM_ID, "itemWrapper.getSourceItem() instance of PageModule " + collectionItemView.getUrl() + " / " + collectionItemView.getContentType());
                    if (pageModule.getContentItems() != null && pageModule.getContentItems().size() > 0) {
                        this.f40724a = (BaseContentItem) pageModule.getContentItems().get(0);
                    }
                }
            }
        } else if (collectionItemView instanceof BaseContentItem) {
            this.f40724a = (BaseContentItem) collectionItemView;
        }
        BaseContentItem baseContentItem = this.f40724a;
        if (baseContentItem != null) {
            if (baseContentItem.getContentType() == 6) {
                this.f40725b.j0(BR.isTrackActionVisible, Boolean.FALSE);
            } else if (this.f40724a.isDownloaded()) {
                this.f40725b.j0(BR.isTrackActionVisible, Boolean.TRUE);
            }
            h(this.f40724a);
            b(this.f40724a);
        }
    }

    private void setController(R0 r10) {
        this.f40725b.j0(95, r10);
    }

    private void setIsEditMode(boolean z10) {
        this.f40725b.j0(219, Boolean.valueOf(z10));
    }

    private void setPosition(int i10) {
        this.f40725b.j0(336, Integer.valueOf(i10));
    }

    private void setProgress(float f10) {
        this.f40725b.j0(BR.progress, Float.valueOf(f10));
    }

    public final void b(BaseContentItem baseContentItem) {
        if (com.apple.android.music.download.controller.a.f() == null) {
            baseContentItem.setDownloading(false);
        }
        WeakReference<p398t8.e> weakReference = this.f40730g;
        if (weakReference.get() != null && weakReference.get().c(Long.toString(baseContentItem.getPersistentId()))) {
            baseContentItem.setDownloaded(true);
            baseContentItem.setDownloading(false);
        }
        if (weakReference.get() != null) {
            p398t8.e eVar = weakReference.get();
            String id2 = Long.toString(baseContentItem.getPersistentId());
            eVar.getClass();
            kotlin.jvm.internal.l.g(id2, "id");
            p398t8.d dVar = eVar.f76166a.get(id2);
            if (dVar != null && (dVar == p398t8.d.ERROR || dVar == p398t8.d.CANCEL)) {
                baseContentItem.setDownloaded(false);
                baseContentItem.setDownloading(false);
            }
        }
        if (weakReference.get() != null && weakReference.get().b(Long.toString(baseContentItem.getPersistentId()))) {
            baseContentItem.setDownloading(true);
        }
        if (baseContentItem.isDownloaded()) {
            if (baseContentItem.isInLibrary()) {
                setState(3);
            } else {
                setState(0);
            }
        } else if (baseContentItem.isDownloading()) {
            setState(2);
            float fG = com.apple.android.music.download.controller.a.g(Long.toString(baseContentItem.getPersistentId()));
            if (fG > 0.0f) {
                baseContentItem.setLoading(false);
            }
            baseContentItem.setProgress(fG);
            setProgress(fG);
        } else if (baseContentItem.isInLibrary()) {
            setState(1);
        } else {
            setState(0);
        }
        if (baseContentItem.isLoading()) {
            setState(4);
        }
    }

    public void d() {
        setState(2);
    }

    public final boolean f(E9.b bVar) {
        BaseContentItem baseContentItem = this.f40724a;
        return (baseContentItem == null || baseContentItem.getCollectionPersistentId() == 0 || bVar.f3288b != this.f40724a.getCollectionPersistentId()) ? false : true;
    }

    public final boolean g(E9.b bVar) {
        BaseContentItem baseContentItem = this.f40724a;
        if (baseContentItem == null) {
            return false;
        }
        long j10 = bVar.f3288b;
        if (j10 != 0 && j10 == baseContentItem.getPersistentId()) {
            return true;
        }
        String str = bVar.f3287a;
        return str != null && str.equals(this.f40724a.getId());
    }

    public ViewDataBinding getBinding() {
        return this.f40725b;
    }

    public abstract int getBindingLayoutId();

    public p398t8.c getProgressListener() {
        if (this.f40727d == null) {
            this.f40727d = new c();
        }
        return this.f40727d;
    }

    public final void h(BaseContentItem baseContentItem) {
        baseContentItem.setProgress(-1.0f);
        setProgress(-1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Xj.c cVar = Nj.Y.f13596a;
        Oj.e dispatcher = Uj.q.f22955a;
        kotlin.jvm.internal.l.g(dispatcher, "dispatcher");
        C2505d c2505dA = Nj.H.a(dispatcher);
        C0493a c0493a = new C0493a();
        P9.f fVar = P9.f.f15333a;
        this.f40732j = C1699g.c(c2505dA, null, null, new P9.h(c0493a, null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Nj.J0 j10 = this.f40732j;
        if (j10 == null || !j10.isActive()) {
            return;
        }
        this.f40732j.a(null);
    }

    public void onEventMainThread(AddDownloadStateButtonLoadingEvent addDownloadStateButtonLoadingEvent) {
        if (g(addDownloadStateButtonLoadingEvent)) {
            setState(4);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            if (!p248lh.b.b().e(this)) {
                p248lh.b.b().j(0, this, false);
            }
            if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
                if (this.f40731h == null) {
                    this.f40731h = new Ah.a();
                }
                this.f40731h.c(F9.o.l(null, getLibraryStateObserver()).j(new J3.A(3), new D0().a()));
            } else {
                setEnableButton(true);
            }
            com.apple.android.music.download.controller.a.q(getProgressListener());
            return;
        }
        c cVar = this.f40727d;
        if (cVar != null) {
            com.apple.android.music.download.controller.a.u(cVar);
        }
        if (p248lh.b.b().e(this)) {
            p248lh.b.b().l(this);
        }
        Ah.a aVar = this.f40731h;
        if (aVar != null) {
            aVar.d();
        }
    }

    public void setAvailable(boolean z10) {
        this.f40725b.j0(BR.isAvailable, Boolean.valueOf(z10));
    }

    public void setDownloading(boolean z10) {
        this.f40724a.setDownloading(z10);
    }

    public void setEnableButton(boolean z10) {
        if (z10 == this.f40729f) {
            return;
        }
        if (z10) {
            e();
        } else {
            c();
        }
        this.f40729f = z10;
    }

    public void setIsItemSelected(boolean z10) {
        this.f40725b.j0(BR.isItemSelected, Boolean.valueOf(z10));
    }

    public void setIsShowOffYourPlaylistMode(boolean z10) {
        this.f40725b.j0(BR.isShowOffYourPlaylistMode, Boolean.valueOf(z10));
    }

    public void setLoading(boolean z10) {
        this.f40725b.j0(BR.progress, Float.valueOf(-1.0f));
        this.f40724a.setLoading(z10);
    }

    public void setState(int i10) {
        int i11 = this.f40726c;
        if (i11 == i10) {
            setActionEnabled(i11);
            this.f40725b.j0(92, this.f40724a);
            return;
        }
        this.f40726c = i10;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                setDownloading(true);
                com.apple.android.music.download.controller.a.q(getProgressListener());
                setClickable(false);
            } else if (i10 == 3) {
                setLoading(false);
                setDownloading(false);
                setClickable(false);
            } else if (i10 != 4) {
                setClickable(false);
            } else {
                setLoading(true);
                setClickable(true);
            }
            z10 = true;
        } else {
            setLoading(false);
            setDownloading(false);
        }
        setActionEnabled(this.f40726c);
        this.f40725b.j0(92, this.f40724a);
        if (!(this instanceof PageHeaderActionButton)) {
            this.f40725b.j0(BR.isTrackActionVisible, Boolean.valueOf(z10));
        } else {
            this.f40725b.j0(BR.isTrackActionVisible, Boolean.TRUE);
            setClickable(true);
        }
    }

    public void setSwipingActionSupported(boolean z10) {
        this.f40725b.j0(BR.isSwipingActionSupported, Boolean.valueOf(z10));
    }

    public AbstractC3407a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC3407a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40726c = 100;
        this.f40729f = true;
        if (context instanceof BaseActivity) {
            this.f40730g = new WeakReference<>(((BaseActivity) context).f41165q0);
        }
        setFocusable(true);
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadedEvent addDownloadStateButtonDownloadedEvent) {
        if (g(addDownloadStateButtonDownloadedEvent)) {
            this.f40724a.setProgress(-1.0f);
            setState(3);
        }
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadEvent addDownloadStateButtonDownloadEvent) {
        if (g(addDownloadStateButtonDownloadEvent)) {
            setState(1);
        }
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadingEvent addDownloadStateButtonDownloadingEvent) {
        if (g(addDownloadStateButtonDownloadingEvent)) {
            setState(2);
        }
    }

    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        Dh.b<p398t8.c, Boolean> bVarA = downloadServiceProgressAvailableEvent.a();
        if (this.f40724a == null || bVarA == null) {
            return;
        }
        try {
            p398t8.c progressListener = getProgressListener();
            BaseContentItem item = this.f40724a;
            com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
            kotlin.jvm.internal.l.g(item, "item");
            bVarA.a(Boolean.valueOf(item.getPersistentId() != 0), progressListener);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void c() {
    }

    public void e() {
    }
}
