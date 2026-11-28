package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Iterator;
import java.util.Set;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10750A implements InterfaceC23302c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10785B f39759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f39760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f39761c;

    public C10750A(C10785B c10785b, String str, long j10) {
        this.f39759a = c10785b;
        this.f39760b = str;
        this.f39761c = j10;
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return String.valueOf(this.f39761c);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
        C10785B c10785b = this.f39759a;
        Set<Integer> itemIndexesById = c10785b.f39831a.getItemIndexesById(this.f39760b);
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = c10785b.f39831a.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    itemAtPos.getTitle();
                }
                if (itemAtPos != null) {
                    itemAtPos.getPersistentId();
                }
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                        LibraryAttributes libraryAttributes2 = itemAtPos.getLibraryAttributes();
                        if (libraryAttributes2 != null) {
                            libraryAttributes2.setActionButtonState(2);
                        }
                        Attributes attributes = itemAtPos.getAttributes();
                        if (attributes != null) {
                            attributes.setDownloadProgress(Float.valueOf(f10));
                        }
                    } else {
                        Attributes attributes2 = itemAtPos.getAttributes();
                        if (attributes2 != null) {
                            attributes2.setDownloadProgress(Float.valueOf(0.0f));
                        }
                    }
                    c10785b.f39831a.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        c10785b.f39831a.refreshData();
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return true;
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
    }
}
