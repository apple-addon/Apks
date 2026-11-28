package K;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.Objects;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: K.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1554q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9768a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9771d;

    public /* synthetic */ C1554q(TextureViewSurfaceTextureListenerC1546m textureViewSurfaceTextureListenerC1546m, p308oi.l lVar, boolean z10) {
        this.f9770c = textureViewSurfaceTextureListenerC1546m;
        this.f9771d = lVar;
        this.f9769b = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        SurfaceTexture surfaceTexture;
        Object obj2 = this.f9770c;
        boolean z10 = this.f9769b;
        Object obj3 = this.f9771d;
        switch (this.f9768a) {
            case 0:
                TextureView textureView = (TextureView) obj;
                if (!O1.l.b(0L, 0L) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                    surfaceTexture.setDefaultBufferSize((int) 0, (int) 0);
                }
                TextureViewSurfaceTextureListenerC1546m textureViewSurfaceTextureListenerC1546m = (TextureViewSurfaceTextureListenerC1546m) obj2;
                textureViewSurfaceTextureListenerC1546m.getClass();
                if (textureView.getSurfaceTextureListener() != textureViewSurfaceTextureListenerC1546m) {
                    ((p308oi.l) obj3).invoke(textureViewSurfaceTextureListenerC1546m);
                    textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC1546m);
                }
                textureView.setOpaque(z10);
                textureView.setTransform(null);
                break;
            default:
                String query = (String) obj;
                kotlin.jvm.internal.l.g(query, "query");
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj3;
                if (z10 && ((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue()) == com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT && query.length() > 0) {
                    ((PlaylistEditViewModel) obj2).setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT);
                }
                int i10 = p453w7.i0.f80492a;
                Objects.toString((com.apple.android.music.collection.mediaapi.viewmodel.j) interfaceC7000t0.getValue());
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C1554q(boolean z10, PlaylistEditViewModel playlistEditViewModel, InterfaceC7000t0 interfaceC7000t0) {
        this.f9769b = z10;
        this.f9770c = playlistEditViewModel;
        this.f9771d = interfaceC7000t0;
    }
}
