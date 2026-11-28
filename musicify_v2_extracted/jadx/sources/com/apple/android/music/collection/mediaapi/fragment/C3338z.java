package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3338z implements p398t8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f39335a;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39336a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            try {
                iArr[p398t8.d.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p398t8.d.CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p398t8.d.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p398t8.d.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p398t8.d.SERVICE_OUT_OF_STORAGE.ordinal()] = 7;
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
            f39336a = iArr;
        }
    }

    public C3338z(B b10) {
        this.f39335a = b10;
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:104:0x0192  */
    /* JADX WARN: Code duplicated, block: B:106:0x0197 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:125:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x012d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:99:0x0183  */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v4, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v6, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r12v7, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v10, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v13, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v14, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v16, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v19, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v21, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v23, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v31, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
        Set<Integer> itemIndexesById;
        Set<Integer> set;
        Iterator<T> it;
        int iIntValue;
        MediaEntity itemAtPos;
        LibraryAttributes libraryAttributes;
        String id2;
        Long persistentId;
        int i10;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        LibraryAttributes libraryAttributes5;
        Long persistentId2;
        long jLongValue;
        LibraryAttributes libraryAttributes6;
        LibraryAttributes libraryAttributes7;
        LibraryAttributes libraryAttributes8;
        LibraryAttributes libraryAttributes9;
        kotlin.jvm.internal.l.g(newState, "newState");
        if (bVar != null) {
            bVar.getId();
        }
        B b10 = this.f39335a;
        b10.f38660a.getPersistentId();
        newState.toString();
        if (newState == p398t8.d.SERVICE_CANCEL_ALL || newState == p398t8.d.SERVICE_COMPLETE_ALL || newState == p398t8.d.SERVICE_OUT_OF_STORAGE) {
            newState.toString();
            b10.f38660a.reloadData(false);
            b10.f38660a.invalidateOptionsMenu();
            return;
        }
        if (bVar != null) {
            if (bVar.f76161a) {
                ?? r10 = b10.f38660a;
                String id3 = bVar.getId();
                kotlin.jvm.internal.l.f(id3, "getId(...)");
                if (!r10.isCurrentCollection(Long.parseLong(id3))) {
                    if (!b10.f38660a.isCurrentCollection(bVar.getId())) {
                        itemIndexesById = b10.f38660a.getItemIndexesById(bVar.getId());
                        if (itemIndexesById != null) {
                            it = itemIndexesById.iterator();
                            while (it.hasNext()) {
                                iIntValue = ((Number) it.next()).intValue();
                                itemAtPos = b10.f38660a.getItemAtPos(iIntValue);
                                if (itemAtPos == null) {
                                    libraryAttributes = itemAtPos.getLibraryAttributes();
                                    if (libraryAttributes == null) {
                                        persistentId2 = itemAtPos.getPersistentId();
                                        if (persistentId2 != null) {
                                            jLongValue = persistentId2.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        libraryAttributes = new ItemLibraryAttributes(jLongValue);
                                    }
                                    itemAtPos.setLibraryAttributes(libraryAttributes);
                                    id2 = itemAtPos.getId();
                                    persistentId = itemAtPos.getPersistentId();
                                    i10 = a.f39336a[newState.ordinal()];
                                    if (i10 != 1) {
                                        libraryAttributes2 = itemAtPos.getLibraryAttributes();
                                        if (libraryAttributes2 != null) {
                                            libraryAttributes2.setActionButtonState(8);
                                        }
                                        if (id2 != null && persistentId != null) {
                                            com.apple.android.music.download.controller.a.q(B.a(b10, id2, persistentId.longValue()));
                                        }
                                    } else if (i10 != 2 || i10 == 3) {
                                        libraryAttributes3 = itemAtPos.getLibraryAttributes();
                                        if (libraryAttributes3 != null) {
                                            libraryAttributes3.setDownloaded(false);
                                        }
                                        libraryAttributes4 = itemAtPos.getLibraryAttributes();
                                        if (libraryAttributes4 != null) {
                                            libraryAttributes4.setActionButtonState(1);
                                        }
                                        if (id2 != null && persistentId != null) {
                                            com.apple.android.music.download.controller.a.u(B.a(b10, id2, persistentId.longValue()));
                                        }
                                    } else if (i10 == 4) {
                                        LibraryAttributes libraryAttributes10 = itemAtPos.getLibraryAttributes();
                                        if (libraryAttributes10 != null) {
                                            libraryAttributes10.setDownloaded(true);
                                        }
                                        LibraryAttributes libraryAttributes11 = itemAtPos.getLibraryAttributes();
                                        if (libraryAttributes11 != null) {
                                            libraryAttributes11.setActionButtonState(3);
                                        }
                                        if (id2 != null && persistentId != null) {
                                            com.apple.android.music.download.controller.a.u(B.a(b10, id2, persistentId.longValue()));
                                        }
                                    } else if ((i10 == 8 || i10 == 9) && (libraryAttributes5 = itemAtPos.getLibraryAttributes()) != null) {
                                        libraryAttributes5.setActionButtonState(8);
                                    }
                                    b10.f38660a.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                                }
                            }
                        }
                        set = itemIndexesById;
                        if (set != null || set.isEmpty()) {
                            return;
                        }
                        b10.f38660a.refreshData();
                        return;
                    }
                }
            } else if (!b10.f38660a.isCurrentCollection(bVar.getId())) {
                itemIndexesById = b10.f38660a.getItemIndexesById(bVar.getId());
                if (itemIndexesById != null) {
                    it = itemIndexesById.iterator();
                    while (it.hasNext()) {
                        iIntValue = ((Number) it.next()).intValue();
                        itemAtPos = b10.f38660a.getItemAtPos(iIntValue);
                        if (itemAtPos == null) {
                            libraryAttributes = itemAtPos.getLibraryAttributes();
                            if (libraryAttributes == null) {
                                persistentId2 = itemAtPos.getPersistentId();
                                if (persistentId2 != null) {
                                    jLongValue = persistentId2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                libraryAttributes = new ItemLibraryAttributes(jLongValue);
                            }
                            itemAtPos.setLibraryAttributes(libraryAttributes);
                            id2 = itemAtPos.getId();
                            persistentId = itemAtPos.getPersistentId();
                            i10 = a.f39336a[newState.ordinal()];
                            if (i10 != 1) {
                                libraryAttributes2 = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes2 != null) {
                                    libraryAttributes2.setActionButtonState(8);
                                }
                                if (id2 != null) {
                                    com.apple.android.music.download.controller.a.q(B.a(b10, id2, persistentId.longValue()));
                                }
                            } else if (i10 != 2) {
                                libraryAttributes3 = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes3 != null) {
                                    libraryAttributes3.setDownloaded(false);
                                }
                                libraryAttributes4 = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes4 != null) {
                                    libraryAttributes4.setActionButtonState(1);
                                }
                                if (id2 != null) {
                                    com.apple.android.music.download.controller.a.u(B.a(b10, id2, persistentId.longValue()));
                                }
                            } else {
                                libraryAttributes3 = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes3 != null) {
                                    libraryAttributes3.setDownloaded(false);
                                }
                                libraryAttributes4 = itemAtPos.getLibraryAttributes();
                                if (libraryAttributes4 != null) {
                                    libraryAttributes4.setActionButtonState(1);
                                }
                                if (id2 != null) {
                                    com.apple.android.music.download.controller.a.u(B.a(b10, id2, persistentId.longValue()));
                                }
                            }
                            b10.f38660a.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                        }
                    }
                }
                set = itemIndexesById;
                if (set != null) {
                    return;
                } else {
                    return;
                }
            }
            switch (a.f39336a[newState.ordinal()]) {
                case 1:
                    MediaEntity data = b10.f38660a.getData();
                    if (data != null && (libraryAttributes6 = data.getLibraryAttributes()) != null) {
                        libraryAttributes6.setActionButtonState(2);
                    }
                    if (b10.f38660a.getData() instanceof Album) {
                        b10.f38660a.refreshData();
                    } else {
                        b10.f38660a.refreshData();
                    }
                    b10.f38660a.invalidateOptionsMenu();
                    break;
                case 2:
                case 3:
                    MediaEntity data2 = b10.f38660a.getData();
                    if (data2 != null && (libraryAttributes7 = data2.getLibraryAttributes()) != null) {
                        libraryAttributes7.setDownloaded(false);
                    }
                    b10.f38660a.reloadData(false);
                    break;
                case 4:
                    MediaEntity data3 = b10.f38660a.getData();
                    if (data3 != null && (libraryAttributes9 = data3.getLibraryAttributes()) != null) {
                        libraryAttributes9.setDownloaded(true);
                    }
                    MediaEntity data4 = b10.f38660a.getData();
                    if (data4 != null && (libraryAttributes8 = data4.getLibraryAttributes()) != null) {
                        libraryAttributes8.setActionButtonState(3);
                    }
                    MediaEntity data5 = b10.f38660a.getData();
                    LibraryAttributes libraryAttributes12 = data5 != null ? data5.getLibraryAttributes() : null;
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes12 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes12 : null;
                    if (albumLibraryAttributes != null) {
                        albumLibraryAttributes.setDownloadedItemCount(albumLibraryAttributes.getLibraryItemCount());
                    }
                    b10.f38660a.reloadData(false);
                    break;
                case 5:
                case 6:
                case 7:
                    b10.f38660a.reloadData(false);
                    b10.f38660a.invalidateOptionsMenu();
                    break;
            }
        }
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
    }
}
