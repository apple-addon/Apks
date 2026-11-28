package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroup;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;", "context", "Landroid/content/Context;", "viewModel", "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V", "getContext", "()Landroid/content/Context;", "TAG", "", "buildModels", "", "emojisResult", "populateModel", "emojiItems", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboardEpoxyController extends TypedEpoxyController<EmojiResult> {
    public static final int $stable = 8;
    private final String TAG;
    private final Context context;
    private final EmojiKeyboardViewModel viewModel;

    public EmojiKeyboardEpoxyController(Context context, EmojiKeyboardViewModel viewModel) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        this.context = context;
        this.viewModel = viewModel;
        this.TAG = "EmojiKeyboardEpoxyController";
    }

    private final void populateModel(List<Emoji> emojiItems) {
        if (emojiItems != null) {
            for (Emoji emoji : emojiItems) {
                com.apple.android.music.X x10 = new com.apple.android.music.X();
                x10.p(emoji.getName());
                String emojiInUnicode = emoji.getEmojiInUnicode();
                x10.t();
                x10.l = emojiInUnicode;
                emoji.getHasVariation();
                emoji.getVariationList().size();
                Boolean boolValueOf = Boolean.valueOf(emoji.getHasVariation());
                x10.t();
                x10.f38243x = boolValueOf;
                Od.h hVar = new Od.h(emoji, this);
                x10.t();
                x10.f38242k = hVar;
                add(x10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateModel$lambda$6$lambda$5$lambda$4(final Emoji emoji, final EmojiKeyboardEpoxyController emojiKeyboardEpoxyController, com.apple.android.music.X x10, AbstractC3235l.a aVar, int i10) {
        aVar.f37500a.f30564d.setOnLongClickListener(new View.OnLongClickListener(emojiKeyboardEpoxyController) { // from class: com.apple.android.music.common.actionsheet.H

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EmojiKeyboardEpoxyController f40793b;

            {
                this.f40793b = emojiKeyboardEpoxyController;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return EmojiKeyboardEpoxyController.populateModel$lambda$6$lambda$5$lambda$4$lambda$2(emoji, this.f40793b, view);
            }
        });
        aVar.f37500a.f30564d.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmojiKeyboardEpoxyController.populateModel$lambda$6$lambda$5$lambda$4$lambda$3(this.f40794a, emoji, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean populateModel$lambda$6$lambda$5$lambda$4$lambda$2(Emoji emoji, EmojiKeyboardEpoxyController emojiKeyboardEpoxyController, View view) {
        if (!emoji.getHasVariation()) {
            return true;
        }
        EmojiKeyboardViewModel emojiKeyboardViewModel = emojiKeyboardEpoxyController.viewModel;
        kotlin.jvm.internal.l.d(view);
        emojiKeyboardViewModel.updateSelectedEmojiKeyVariation(new com.apple.android.music.common.views.Y(emoji, view));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateModel$lambda$6$lambda$5$lambda$4$lambda$3(EmojiKeyboardEpoxyController emojiKeyboardEpoxyController, Emoji emoji, View view) {
        emojiKeyboardEpoxyController.viewModel.updateEmojiKeySelected(emoji.getEmojiInUnicode());
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(EmojiResult emojisResult) {
        List<EmojiGroup> emojiGroups;
        List<Emoji> emojiItems;
        if (emojisResult != null && (emojiItems = emojisResult.getEmojiItems()) != null && (!emojiItems.isEmpty())) {
            populateModel(emojisResult.getEmojiItems());
        }
        if (emojisResult == null || (emojiGroups = emojisResult.getEmojiGroups()) == null) {
            return;
        }
        Iterator<T> it = emojiGroups.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((EmojiGroup) it.next()).getSubGroups().iterator();
            while (it2.hasNext()) {
                populateModel(((EmojiSubGroup) it2.next()).getEmojis());
            }
        }
    }
}
