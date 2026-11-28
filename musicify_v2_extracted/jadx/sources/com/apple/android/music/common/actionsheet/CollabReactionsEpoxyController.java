package com.apple.android.music.common.actionsheet;

import android.content.Context;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C4191w0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "context", "Landroid/content/Context;", "viewModel", "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V", "getContext", "()Landroid/content/Context;", "getViewModel", "()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "TAG", "", "buildModels", "", "data", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollabReactionsEpoxyController extends TypedEpoxyController<List<? extends MediaEntity>> {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private final ReactionsViewModel viewModel;

    public CollabReactionsEpoxyController(Context context, ReactionsViewModel viewModel) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.context = context;
        this.viewModel = viewModel;
        this.TAG = "CollabReactionsEpoxyController";
    }

    public final Context getContext() {
        return this.context;
    }

    public final ReactionsViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(List<? extends MediaEntity> data) {
        if (data != null) {
            for (MediaEntity mediaEntity : data) {
                C4191w0 c4191w0 = new C4191w0();
                Attributes attributes = mediaEntity.getAttributes();
                String personArtworkURL = null;
                String reaction = attributes != null ? attributes.getReaction() : null;
                c4191w0.p(reaction + mediaEntity.getTitle());
                mediaEntity.getTitle();
                Attributes attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    attributes2.getReaction();
                }
                String title = mediaEntity.getTitle();
                c4191w0.t();
                c4191w0.f51555k = title;
                Attributes attributes3 = mediaEntity.getAttributes();
                String reaction2 = attributes3 != null ? attributes3.getReaction() : null;
                c4191w0.t();
                c4191w0.l = reaction2;
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                ReactionsLibraryAttributes reactionsLibraryAttributes = libraryAttributes instanceof ReactionsLibraryAttributes ? (ReactionsLibraryAttributes) libraryAttributes : null;
                if (reactionsLibraryAttributes != null) {
                    personArtworkURL = reactionsLibraryAttributes.getPersonArtworkURL();
                }
                c4191w0.t();
                c4191w0.f51556x = personArtworkURL;
                add(c4191w0);
            }
        }
    }
}
