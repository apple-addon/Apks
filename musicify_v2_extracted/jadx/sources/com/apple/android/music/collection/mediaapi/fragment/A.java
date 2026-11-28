package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f38590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f38592c;

    public A(B b10, String str, long j10) {
        this.f38590a = b10;
        this.f38591b = str;
        this.f38592c = j10;
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return String.valueOf(this.f38592c);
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
    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
        B b10 = this.f38590a;
        Set<Integer> itemIndexesById = b10.f38660a.getItemIndexesById(this.f38591b);
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = b10.f38660a.getItemAtPos(iIntValue);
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
                    b10.f38660a.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        b10.f38660a.refreshData();
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return true;
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
    }
}
