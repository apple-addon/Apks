package p212K;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;
import p927w7.C24363i0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: K.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3040q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9880a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f9881b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9882c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9883d;

    public /* synthetic */ C3040q(TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m, InterfaceC21233l interfaceC21233l, boolean z10) {
        this.f9882c = textureViewSurfaceTextureListenerC3028m;
        this.f9883d = interfaceC21233l;
        this.f9881b = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        SurfaceTexture surfaceTexture;
        Object obj2 = this.f9882c;
        boolean z10 = this.f9881b;
        Object obj3 = this.f9883d;
        switch (this.f9880a) {
            case 0:
                TextureView textureView = (TextureView) obj;
                if (!C4298l.m6491b(0L, 0L) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                    surfaceTexture.setDefaultBufferSize((int) 0, (int) 0);
                }
                TextureViewSurfaceTextureListenerC3028m textureViewSurfaceTextureListenerC3028m = (TextureViewSurfaceTextureListenerC3028m) obj2;
                textureViewSurfaceTextureListenerC3028m.getClass();
                if (textureView.getSurfaceTextureListener() != textureViewSurfaceTextureListenerC3028m) {
                    ((InterfaceC21233l) obj3).invoke(textureViewSurfaceTextureListenerC3028m);
                    textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC3028m);
                }
                textureView.setOpaque(z10);
                textureView.setTransform(null);
                break;
            default:
                String query = (String) obj;
                C19981l.m26525g(query, "query");
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj3;
                if (z10 && ((EnumC11156j) interfaceC25623t0.getValue()) == EnumC11156j.PRE_INPUT && query.length() > 0) {
                    ((PlaylistEditViewModel) obj2).setEditState(EnumC11156j.INPUT);
                }
                int i10 = C24363i0.f82327a;
                Objects.toString((EnumC11156j) interfaceC25623t0.getValue());
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C3040q(boolean z10, PlaylistEditViewModel playlistEditViewModel, InterfaceC25623t0 interfaceC25623t0) {
        this.f9881b = z10;
        this.f9882c = playlistEditViewModel;
        this.f9883d = interfaceC25623t0;
    }
}
