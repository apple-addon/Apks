package com.apple.android.music.commerce.model.mappers;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/mappers/DataListMapper;", "I", "O", "Lcom/apple/android/music/commerce/model/mappers/ListMapper;", "mapper", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "<init>", "(Lcom/apple/android/music/commerce/model/mappers/DataMapper;)V", "map", "", "input", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DataListMapper<I, O> implements ListMapper<I, O> {
    private final DataMapper<I, O> mapper;

    public DataListMapper(DataMapper<I, O> mapper) {
        C19981l.m26525g(mapper, "mapper");
        this.mapper = mapper;
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public List<O> map(List<? extends I> input) {
        C19981l.m26525g(input, "input");
        List<? extends I> list = input;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.mapper.map((I) it.next()));
        }
        return arrayList;
    }
}
